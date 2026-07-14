package com.example.perpustakaanapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "perpustakaan.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_BUKU = "buku";

    public static final String COL_ID = "id";
    public static final String COL_KODE = "kode_buku";
    public static final String COL_JUDUL = "judul";
    public static final String COL_PENULIS = "penulis";
    public static final String COL_TAHUN = "tahun";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query = "CREATE TABLE " + TABLE_BUKU + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_KODE + " TEXT UNIQUE, "
                + COL_JUDUL + " TEXT, "
                + COL_PENULIS + " TEXT, "
                + COL_TAHUN + " TEXT)";

        db.execSQL(query);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUKU);
        onCreate(db);

    }

    // ===========================
    // SIMPAN DATA
    // ===========================

    public boolean insertBuku(String kode,
                              String judul,
                              String penulis,
                              String tahun) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_KODE, kode);
        values.put(COL_JUDUL, judul);
        values.put(COL_PENULIS, penulis);
        values.put(COL_TAHUN, tahun);

        long result = db.insert(TABLE_BUKU, null, values);

        db.close();

        return result != -1;

    }

    // ===========================
    // TAMPILKAN SEMUA DATA
    // ===========================

    public Cursor getAllData() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_BUKU + " ORDER BY id DESC",
                null
        );

    }

    // ===========================
    // UPDATE DATA
    // ===========================

    public boolean updateBuku(String kode,
                              String judul,
                              String penulis,
                              String tahun) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_JUDUL, judul);
        values.put(COL_PENULIS, penulis);
        values.put(COL_TAHUN, tahun);

        int result = db.update(
                TABLE_BUKU,
                values,
                COL_KODE + "=?",
                new String[]{kode}
        );

        db.close();

        return result > 0;

    }

    // ===========================
    // HAPUS DATA
    // ===========================

    public boolean deleteBuku(String kode) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_BUKU,
                COL_KODE + "=?",
                new String[]{kode}
        );

        db.close();

        return result > 0;

    }

    // ===========================
    // CEK KODE BUKU
    // ===========================

    public boolean cekKodeBuku(String kode) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_BUKU + " WHERE " + COL_KODE + "=?",
                new String[]{kode}
        );

        boolean ada = cursor.getCount() > 0;

        cursor.close();
        db.close();

        return ada;

    }

}