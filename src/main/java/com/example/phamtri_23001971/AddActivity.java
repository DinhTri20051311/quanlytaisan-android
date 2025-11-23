package com.example.phamtri_23001971;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddActivity extends AppCompatActivity {

    private EditText edtName, edtPrice, edtUnit;
    private Button btnAdd;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        edtName = findViewById(R.id.edtName);
        edtPrice = findViewById(R.id.edtPrice);
        edtUnit = findViewById(R.id.edtUnit);
        btnAdd = findViewById(R.id.btnAdd);
        databaseHelper = new DatabaseHelper(this);

        btnAdd.setOnClickListener(v -> {
            String name = edtName.getText().toString();
            String unit = edtUnit.getText().toString();
            String priceStr = edtPrice.getText().toString();

            if (name.isEmpty() || unit.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            double price = Double.parseDouble(priceStr);
            Product p = new Product(name, price, unit);
            databaseHelper.addProduct(p);

            Toast.makeText(this, "Thêm sản phẩm thành công", Toast.LENGTH_SHORT).show();

            // Trả kết quả về MainActivity
            setResult(RESULT_OK);
            finish();
        });
    }
}
