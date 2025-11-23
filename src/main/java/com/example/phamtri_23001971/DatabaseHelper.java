package com.example.phamtri_23001971;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ProductDB";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_PRODUCT = "products";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_UNIT = "unit";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_PRODUCT + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT, " +
                COLUMN_PRICE + " REAL, " +
                COLUMN_UNIT + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCT);
        onCreate(db);
    }

    // Thêm sản phẩm
    public void addProduct(Product p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, p.getName());
        values.put(COLUMN_PRICE, p.getPrice());
        values.put(COLUMN_UNIT, p.getUnit());

        db.insert(TABLE_PRODUCT, null, values);
        db.close();
    }

    // Lấy tất cả sản phẩm
    public List<Product> getAllProducts() {
        List<Product> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCT, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE));
                String unit = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_UNIT));
                productList.add(new Product(id, name, price, unit));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return productList;
    }

    // Xoá sản phẩm theo ID
    public void deleteProduct(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PRODUCT, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Tìm kiếm sản phẩm theo tên, giá và đơn vị
    public List<Product> searchProduct(String name, String priceStr, String unit) {
        List<Product> resultList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_PRODUCT + " WHERE 1=1";
        List<String> argsList = new ArrayList<>();

        if (!name.isEmpty()) {
            query += " AND " + COLUMN_NAME + " LIKE ?";
            argsList.add("%" + name + "%");
        }
        if (!priceStr.isEmpty()) {
            query += " AND " + COLUMN_PRICE + " = ?";
            argsList.add(priceStr);
        }
        if (!unit.isEmpty()) {
            query += " AND " + COLUMN_UNIT + " LIKE ?";
            argsList.add("%" + unit + "%");
        }

        String[] args = argsList.toArray(new String[0]);
        Cursor cursor = db.rawQuery(query, args);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String pname = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE));
                String punit = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_UNIT));
                resultList.add(new Product(id, pname, price, punit));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return resultList;
    }
}
