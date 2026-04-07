package com.example.catalogoapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class CategoryActivity extends AppCompatActivity {

    public static final String EXTRA_CATEGORY_ID = "categoryId";
    private Product[] currentCategoryProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        // Obtener el ID de la categoría pasada como extra en el intent
        int categoryId = (Integer) getIntent().getExtras().get(EXTRA_CATEGORY_ID);

        // Seleccionar el arreglo de productos correcto
        switch(categoryId) {
            case 0:
                currentCategoryProducts = Product.electronics;
                setTitle("Electrónicos");
                break;
            case 1:
                currentCategoryProducts = Product.clothing;
                setTitle("Ropa");
                break;
            case 2:
                currentCategoryProducts = Product.home;
                setTitle("Hogar");
                break;
        }

        // Crear el ArrayAdapter
        ArrayAdapter<Product> listAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                currentCategoryProducts
        );

        // Asignar el adapter al ListView
        ListView listProducts = (ListView) findViewById(R.id.list_products);
        listProducts.setAdapter(listAdapter);

        // Crear Listener para cuando un producto es seleccionado (Navegar a DetailActivity)
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> listProducts, View itemView, int position, long id) {
                // Pass the product the user clicks on to DetailActivity
                Intent intent = new Intent(CategoryActivity.this, DetailActivity.class);
                intent.putExtra(DetailActivity.EXTRA_PRODUCT_ID, (int) id);
                intent.putExtra(DetailActivity.EXTRA_CATEGORY_ID, categoryId); // necesitamos saber la categoría también
                startActivity(intent);
            }
        };

        listProducts.setOnItemClickListener(itemClickListener);
    }
}
