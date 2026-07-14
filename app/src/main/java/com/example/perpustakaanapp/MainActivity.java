package com.example.perpustakaanapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private CardView cardTambah, cardData, cardTentang;
    private MaterialButton btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initView();

        cardTambah.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FormBukuActivity.class)));

        cardData.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DataBukuActivity.class)));

        cardTentang.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, TentangActivity.class)));

        btnLogout.setOnClickListener(v -> dialogLogout());
    }

    private void initView() {

        cardTambah = findViewById(R.id.cardTambah);
        cardData = findViewById(R.id.cardData);
        cardTentang = findViewById(R.id.cardTentang);
        btnLogout = findViewById(R.id.btnLogout);

    }

    private void dialogLogout() {

        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Apakah Anda yakin ingin keluar dari aplikasi?")
                .setPositiveButton("Ya", (dialog, which) -> {

                    Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);

                })
                .setNegativeButton("Batal", null)
                .show();

    }

    @Override
    public void onBackPressed() {

        dialogLogout();

    }

}