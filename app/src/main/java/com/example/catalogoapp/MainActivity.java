package com.example.catalogoapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Crear OnItemClickListener para las categorías
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> listView, View v, int position, long id) {
                // position 0 = Electrónicos, 1 = Ropa, 2 = Hogar
                Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
                intent.putExtra(CategoryActivity.EXTRA_CATEGORY_ID, (int) id);
                startActivity(intent);
            }
        };

        // Agregar el listener al ListView
        ListView listView = (ListView) findViewById(R.id.list_categories);
        listView.setOnItemClickListener(itemClickListener);
    }
}
