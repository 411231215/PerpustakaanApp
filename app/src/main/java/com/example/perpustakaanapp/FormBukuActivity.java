package com.example.perpustakaanapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.perpustakaanapp.database.DatabaseHelper;

public class FormBukuActivity extends AppCompatActivity {

    private EditText etKode, etJudul, etPenulis, etTahun;
    private Button btnSimpan, btnUpdate, btnHapus, btnKembali;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_buku);

        initView();

        databaseHelper = new DatabaseHelper(this);

        btnSimpan.setOnClickListener(v -> simpanData());

        btnUpdate.setOnClickListener(v -> updateData());

        btnHapus.setOnClickListener(v -> konfirmasiHapus());

        btnKembali.setOnClickListener(v -> finish());

    }

    private void initView() {

        etKode = findViewById(R.id.etKode);
        etJudul = findViewById(R.id.etJudul);
        etPenulis = findViewById(R.id.etPenulis);
        etTahun = findViewById(R.id.etTahun);

        btnSimpan = findViewById(R.id.btnSimpan);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnHapus = findViewById(R.id.btnHapus);
        btnKembali = findViewById(R.id.btnKembali);

    }

    private boolean validasi() {

        if (etKode.getText().toString().trim().isEmpty()) {
            etKode.setError("Kode Buku wajib diisi");
            etKode.requestFocus();
            return false;
        }

        if (etJudul.getText().toString().trim().isEmpty()) {
            etJudul.setError("Judul Buku wajib diisi");
            etJudul.requestFocus();
            return false;
        }

        if (etPenulis.getText().toString().trim().isEmpty()) {
            etPenulis.setError("Penulis wajib diisi");
            etPenulis.requestFocus();
            return false;
        }

        if (etTahun.getText().toString().trim().isEmpty()) {
            etTahun.setError("Tahun wajib diisi");
            etTahun.requestFocus();
            return false;
        }

        return true;

    }

    private void simpanData() {

        if (!validasi()) return;

        if (databaseHelper.cekKodeBuku(etKode.getText().toString().trim())) {

            Toast.makeText(this,
                    "Kode Buku sudah digunakan",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        boolean hasil = databaseHelper.insertBuku(
                etKode.getText().toString().trim(),
                etJudul.getText().toString().trim(),
                etPenulis.getText().toString().trim(),
                etTahun.getText().toString().trim()
        );

        if (hasil) {

            Toast.makeText(this,
                    "Data berhasil disimpan",
                    Toast.LENGTH_SHORT).show();

            clearForm();

        } else {

            Toast.makeText(this,
                    "Data gagal disimpan",
                    Toast.LENGTH_SHORT).show();

        }

    }

    private void updateData() {

        if (!validasi()) return;

        boolean hasil = databaseHelper.updateBuku(
                etKode.getText().toString().trim(),
                etJudul.getText().toString().trim(),
                etPenulis.getText().toString().trim(),
                etTahun.getText().toString().trim()
        );

        if (hasil) {

            Toast.makeText(this,
                    "Data berhasil diupdate",
                    Toast.LENGTH_SHORT).show();

            clearForm();

        } else {

            Toast.makeText(this,
                    "Data tidak ditemukan",
                    Toast.LENGTH_SHORT).show();

        }

    }

    private void konfirmasiHapus() {

        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Yakin ingin menghapus data ini?")
                .setPositiveButton("Ya", (dialog, which) -> hapusData())
                .setNegativeButton("Tidak", null)
                .show();

    }

    private void hapusData() {

        boolean hasil = databaseHelper.deleteBuku(
                etKode.getText().toString().trim()
        );

        if (hasil) {

            Toast.makeText(this,
                    "Data berhasil dihapus",
                    Toast.LENGTH_SHORT).show();

            clearForm();

        } else {

            Toast.makeText(this,
                    "Data tidak ditemukan",
                    Toast.LENGTH_SHORT).show();

        }

    }

    private void clearForm() {

        etKode.setText("");
        etJudul.setText("");
        etPenulis.setText("");
        etTahun.setText("");

        etKode.requestFocus();

    }

}