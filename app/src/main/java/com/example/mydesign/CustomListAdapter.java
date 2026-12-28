package com.example.mydesign;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class CustomListAdapter extends ArrayAdapter<Product> {

    private Context mContext;
    private int mResource;

    public CustomListAdapter(Context context, int resource, List<Product> objects) {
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
            ImageView imageView = listItem.findViewById(R.id.vimg);
            TextView nameTextView = listItem.findViewById(R.id.vproductName);
            TextView priceTextView = listItem.findViewById(R.id.vprice);
            TextView descriptionTextView = listItem.findViewById(R.id.vprdesc);
            Button addButton = listItem.findViewById(R.id.vbtnAdd);

            Picasso.get().load(currentProduct.getImage()).into(imageView);
            nameTextView.setText(currentProduct.getName());
            priceTextView.setText("Rs." + currentProduct.getPrice());
            descriptionTextView.setText(currentProduct.getDescription());

            addButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cart.getInstance().addItemToCart(currentProduct);
                    Intent intent = new Intent(mContext, CartActivity.class);
                    mContext.startActivity(intent);
                }
            });
        }

        return listItem;
    }
}

