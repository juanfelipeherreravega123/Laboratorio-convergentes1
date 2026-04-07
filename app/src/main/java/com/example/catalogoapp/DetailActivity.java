package com.example.catalogoapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_PRODUCT_ID = "productId";
    public static final String EXTRA_CATEGORY_ID = "categoryId";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Obtener la información enviada desde el Intent
        int productId = (Integer) getIntent().getExtras().get(EXTRA_PRODUCT_ID);
        int categoryId = (Integer) getIntent().getExtras().get(EXTRA_CATEGORY_ID);

        // Determinar qué producto mostrar, dependiendo de la categoría y el ID
        Product product = null;
        switch(categoryId) {
            case 0:
                product = Product.electronics[productId];
                break;
            case 1:
                product = Product.clothing[productId];
                break;
            case 2:
                product = Product.home[productId];
                break;
        }

        // Popular los TextViews si el producto no es nulo
        if (product != null) {
            TextView name = (TextView) findViewById(R.id.product_name);
            name.setText(product.getName());

            TextView description = (TextView) findViewById(R.id.product_description);
            description.setText(product.getDescription());

            TextView price = (TextView) findViewById(R.id.product_price);
            price.setText(String.format("$%.2f", product.getPrice()));
            
            setTitle(product.getName());
        }
    }
}
