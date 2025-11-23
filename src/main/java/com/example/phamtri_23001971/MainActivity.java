package com.example.phamtri_23001971;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<Product> productList;
    private ArrayAdapter<Product> adapter;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        databaseHelper = new DatabaseHelper(this);

        // Khởi tạo danh sách và adapter 1 lần
        productList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, productList);
        listView.setAdapter(adapter);

        // Load dữ liệu ban đầu
        loadProducts();

        // Xoá sản phẩm khi nhấn lâu với xác nhận AlertDialog
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Product selectedProduct = productList.get(position);

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Xoá sản phẩm")
                    .setMessage("Bạn có chắc muốn xoá sản phẩm: " + selectedProduct.getName() + "?")
                    .setPositiveButton("Có", (dialog, which) -> {
                        databaseHelper.deleteProduct(selectedProduct.getId());
                        Toast.makeText(MainActivity.this, "Xoá thành công", Toast.LENGTH_SHORT).show();
                        loadProducts();
                    })
                    .setNegativeButton("Không", null)
                    .show();

            return true;
        });
    }

    // Load dữ liệu từ database và cập nhật ListView
    private void loadProducts() {
        productList.clear();
        List<Product> products = databaseHelper.getAllProducts();
        productList.addAll(products);
        adapter.notifyDataSetChanged();
    }

    // Khi quay lại MainActivity, tự động load lại dữ liệu mới
    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }

    // Tạo Option Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    // Xử lý chọn item Menu
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_search) {
            startActivity(new Intent(this, SearchActivity.class));
            return true;
        } else if (id == R.id.menu_add) {
            startActivity(new Intent(this, AddActivity.class));
            return true;
        } else if (id == R.id.menu_delete) {
            startActivity(new Intent(this, DeleteActivity.class));
            return true;
        } else if (id == R.id.menu_myapp) {
            startActivity(new Intent(this, MyAppActivity.class));
            return true;
        } else if (id == R.id.menu_exit) {
            finish(); // đóng app
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
