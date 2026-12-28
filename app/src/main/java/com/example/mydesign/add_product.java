package com.example.mydesign;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Objects;

public class add_product extends AppCompatActivity {

    private static final int PICK_IMAGE = 1;

    private ImageButton productButton;
    private String category;
    private EditText productName, productPrice, productDescription;
    private Button addProductButton;
    private Uri selectedImageUri;
    private RadioGroup radioGroup;
    private DatabaseReference databaseReference;
    private StorageReference storageReference;
    private RadioButton selectedCategoryButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        productButton = findViewById(R.id.productButton);
        productName = findViewById(R.id.productName);
        productPrice = findViewById(R.id.productPrice);
        productDescription = findViewById(R.id.productDescription);
        radioGroup = findViewById(R.id.radioGroup);
        addProductButton = findViewById(R.id.b1);

        // Initialize Firebase Database
        databaseReference = FirebaseDatabase.getInstance().getReference("products");

        // Initialize Firebase Storage
        storageReference = FirebaseStorage.getInstance().getReference();

        productButton.setOnClickListener(view -> openImagePicker());
        addProductButton.setOnClickListener(view -> addProduct());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            selectedImageUri = data.getData();
            if (isImageValid(selectedImageUri)) {
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImageUri);
                    productButton.setImageBitmap(bitmap); // Display the selected image in the ImageButton
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                Toast.makeText(this, "Selected image is not valid. Please choose a different image.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Image selection failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean isImageValid(Uri imageUri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
            return bitmap != null;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void addProduct() {
        String name = productName.getText().toString().trim();
        String price = productPrice.getText().toString().trim();
        String description = productDescription.getText().toString().trim();
        int selectedCategoryId = radioGroup.getCheckedRadioButtonId();

        if (name.isEmpty() || price.isEmpty() || description.isEmpty() || selectedImageUri == null || selectedCategoryId == -1) {
            Toast.makeText(this, "Please fill all the fields, select an image, and choose a category.", Toast.LENGTH_SHORT).show();
            return;
        }

        selectedCategoryButton = findViewById(selectedCategoryId);
        category = selectedCategoryButton.getText().toString().toLowerCase();

        // Generate a unique product ID
        String productId = databaseReference.child(category).push().getKey();
        Product product = new Product(productId, name, price, description);

        if (productId != null) {
            // Upload image to Firebase Storage
            uploadImageToStorage(productId, product);
        }
    }

    private void uploadImageToStorage(String productId, Product product) {
        // Get a reference to store file at products/{productId}/product_image.jpg
        StorageReference imageRef = storageReference.child("products/" + productId + "/product_image.jpg");

        try {
            // Convert image URI to byte array
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImageUri);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
            byte[] data = baos.toByteArray();

            // Upload byte array to Firebase Storage
            UploadTask uploadTask = imageRef.putBytes(data);
            uploadTask.addOnSuccessListener(taskSnapshot -> {
                // Image uploaded successfully, get its download URL
                imageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                    product.setImage(uri.toString());

                    // Save product details to Firebase Database
                    databaseReference.child(category).child(productId).setValue(product)
                            .addOnSuccessListener(aVoid -> {
                                Toast.makeText(add_product.this, "Product added successfully", Toast.LENGTH_SHORT).show();
                                // Clear fields after successful addition
                                clearFields();
                            })
                            .addOnFailureListener(e -> Toast.makeText(add_product.this, "Failed to add product: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                }).addOnFailureListener(e -> {
                    Toast.makeText(add_product.this, "Failed to get image download URL: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }).addOnFailureListener(e -> {
                Toast.makeText(add_product.this, "Failed to upload image: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            });
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to convert image to byte array: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void clearFields() {
        productName.setText("");
        productPrice.setText("");
        productDescription.setText("");
        productButton.setImageResource(R.drawable.final_logo); // Set a placeholder image
        radioGroup.clearCheck();
        selectedImageUri = null;
    }
}