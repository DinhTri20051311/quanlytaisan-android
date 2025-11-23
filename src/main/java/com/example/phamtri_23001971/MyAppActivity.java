package com.example.phamtri_23001971;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MyAppActivity extends AppCompatActivity {

    private ImageView imgCall, imgGmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_myapp);

        imgCall = findViewById(R.id.imgCall);
        imgGmail = findViewById(R.id.imgGmail);

        // Mở ứng dụng gọi điện
        imgCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:84933556688"));
            startActivity(intent);
        });

        // Mở Gmail để gửi Email
        imgGmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:")); // Chỉ định email client
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"example@gmail.com"});
            intent.putExtra(Intent.EXTRA_SUBJECT, "Thông tin sản phẩm");
            startActivity(intent);
        });
    }
}