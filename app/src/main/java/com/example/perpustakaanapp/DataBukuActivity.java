package com.example.perpustakaanapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.perpustakaanapp.adapter.BukuAdapter;
import com.example.perpustakaanapp.database.DatabaseHelper;
import com.example.perpustakaanapp.model.Buku;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class DataBukuActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SearchView searchView;
    private FloatingActionButton fabTambah;
    private TextView txtJumlah;

    private DatabaseHelper databaseHelper;
    private BukuAdapter adapter;
    private ArrayList<Buku> listBuku;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_buku);

        initView();

        databaseHelper = new DatabaseHelper(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        listBuku = new ArrayList<>();
        adapter = new BukuAdapter(this, listBuku);
        recyclerView.setAdapter(adapter);

        loadData();

        fabTambah.setOnClickListener(v -> {

            Intent intent = new Intent(DataBukuActivity.this,
                    FormBukuActivity.class);

            startActivity(intent);

        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

            @Override
            public boolean onQueryTextSubmit(String query) {

                adapter.getFilter().filter(query);
                return false;

            }

            @Override
            public boolean onQueryTextChange(String newText) {

                adapter.getFilter().filter(newText);
                return false;

            }

        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void initView() {

        recyclerView = findViewById(R.id.recyclerView);
        searchView = findViewById(R.id.searchView);
        fabTambah = findViewById(R.id.fabTambah);
        txtJumlah = findViewById(R.id.txtJumlah);

    }

    private void loadData() {

        listBuku.clear();

        Cursor cursor = databaseHelper.getAllData();

        if (cursor.getCount() == 0) {

            txtJumlah.setText("Total Buku : 0");

            Toast.makeText(
                    this,
                    "Belum ada data buku",
                    Toast.LENGTH_SHORT
            ).show();

        } else {

            while (cursor.moveToNext()) {

                listBuku.add(new Buku(

                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)

                ));

            }

            txtJumlah.setText("Total Buku : " + listBuku.size());

        }

        adapter.setData(listBuku);

    }

}