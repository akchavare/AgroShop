package com.example.mydesign;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class CartListAdapter extends ArrayAdapter<Product> {

    private Context mContext;
    private int mResource;

    public CartListAdapter(Context context, int resource, List<Product> objects) {
        super(context, resource, objects);
        this.mContext = context;
        this.mResource = resource;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View listItem = convertView;

        if (listItem == null) {
            listItem = LayoutInflater.from(mContext).inflate(mResource, parent, false);
        }

        Product currentProduct = getItem(position);

        if (currentProduct != null) {
            ImageView imageView = listItem.findViewById(R.id.cimg);
            TextView nameTextView = listItem.findViewById(R.id.cproductName);
            TextView priceTextView = listItem.findViewById(R.id.cprice);
            TextView descriptionTextView = listItem.findViewById(R.id.cprdesc);
            Button minusButton = listItem.findViewById(R.id.cbtnMinus);
            Button addButton = listItem.findViewById(R.id.cbtnAdd);
            TextView quantityTextView = listItem.findViewById(R.id.cprquantity);

            Picasso.get().load(currentProduct.getImage()).into(imageView);
            nameTextView.setText(currentProduct.getName());
            priceTextView.setText("Rs." + currentProduct.getPrice());
            descriptionTextView.setText(currentProduct.getDescription());
            quantityTextView.setText(String.valueOf(currentProduct.getQuantity()));

            addButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int newQuantity = currentProduct.getQuantity() + 1;
                    currentProduct.setQuantity(newQuantity);
                    quantityTextView.setText(String.valueOf(newQuantity));
                }
            });

            minusButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int newQuantity = currentProduct.getQuantity() - 1;
                    if (newQuantity >= 0) {
                        currentProduct.setQuantity(newQuantity);
                        quantityTextView.setText(String.valueOf(newQuantity));
                    }
                }
            });
        }

        return listItem;
    }
}

