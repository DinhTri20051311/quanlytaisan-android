package com.example.phamtri_23001971;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class DeleteActivity extends AppCompatActivity {

    private EditText edtName, edtPrice, edtUnit;
    private Button btnSearch;
    private ListView listView;
    private DatabaseHelper databaseHelper;
    private List<Product> searchResults;
    private ArrayAdapter<Product> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete);

        edtName = findViewById(R.id.edtName);
        edtPrice = findViewById(R.id.edtPrice);
        edtUnit = findViewById(R.id.edtUnit);
        btnSearch = findViewById(R.id.btnSearch);
        listView = findViewById(R.id.listView);
        databaseHelper = new DatabaseHelper(this);

        btnSearch.setOnClickListener(v -> {
            String name = edtName.getText().toString();
            String price = edtPrice.getText().toString();
            String unit = edtUnit.getText().toString();

                searchResults = databaseHelper.searchProduct(name, price, unit);
            adapter = new ArrayAdapter<>(DeleteActivity.this, android.R.layout.simple_list_item_1, searchResults);
            listView.setAdapter(adapter);
        });

        // Click chọn sản phẩm để xóa
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Product p = searchResults.get(position);
            databaseHelper.deleteProduct(p.getId());
            Toast.makeText(DeleteActivity.this, "Xóa thành công", Toast.LENGTH_SHORT).show();
            searchResults.remove(position);
            adapter.notifyDataSetChanged();
        });
    }
}