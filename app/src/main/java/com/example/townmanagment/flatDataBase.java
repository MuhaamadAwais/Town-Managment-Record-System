package com.example.townmanagment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class flatDataBase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "flats.db";
    private static final int VERSION = 1;
    private static final String TABLE_NAME = "flat";

    private static final String COL_FLAT_NO = "flat_no";
    private static final String COL_FLOOR_NO = "floor";
    private static final String COL_TOWN_NAME = "town";
    private static final String COL_FLAT_SIZE = "size";
    private static final String COL_FLAT_DEMAND = "demand";
    private static final String COL_SELLER_NAME = "name";
    private static final String COL_SELLER_PHONE = "phone";

    public flatDataBase(@Nullable Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String db = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_FLAT_NO + " INTEGER PRIMARY KEY, " +
                COL_FLOOR_NO + " INTEGER, " +
                COL_TOWN_NAME + " TEXT, " +
                COL_FLAT_SIZE + " TEXT, " +
                COL_FLAT_DEMAND + " REAL, " +
                COL_SELLER_NAME + " TEXT, " +
                COL_SELLER_PHONE + " TEXT)";
        sqLiteDatabase.execSQL(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    public boolean insertFLat(flatModel model) {
        SQLiteDatabase sqLiteDatabase = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FLAT_NO, model.getFlatNo());
        values.put(COL_FLOOR_NO, model.getFLoorNo());
        values.put(COL_TOWN_NAME, model.getTownName());
        values.put(COL_FLAT_SIZE, model.getSize());
        values.put(COL_FLAT_DEMAND, model.getDemand());
        values.put(COL_SELLER_NAME, model.getSellerNameFlat());
        values.put(COL_SELLER_PHONE, model.getSellerPhoneFlat());

        long result = -1;
        try {
            result = sqLiteDatabase.insert(TABLE_NAME, null, values);
        } catch (Exception e) {
            Log.e("DB_ERROR", "Insert failed: " + e.getMessage());
        } finally {
            sqLiteDatabase.close();
        }

        return result != -1;
    }

    public List<flatModel> getAllFlat() {
        List<flatModel> models = new ArrayList<>();
        SQLiteDatabase sq = this.getReadableDatabase();
        Cursor cr = sq.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cr.moveToFirst()) {
            do {
                int flatno = cr.getInt(cr.getColumnIndexOrThrow(COL_FLAT_NO));
                int floorno = cr.getInt(cr.getColumnIndexOrThrow(COL_FLOOR_NO));
                String townname = cr.getString(cr.getColumnIndexOrThrow(COL_TOWN_NAME));
                String size = cr.getString(cr.getColumnIndexOrThrow(COL_FLAT_SIZE));
                double demand = cr.getDouble(cr.getColumnIndexOrThrow(COL_FLAT_DEMAND));
                String sellername = cr.getString(cr.getColumnIndexOrThrow(COL_SELLER_NAME));
                String sellerphone = cr.getString(cr.getColumnIndexOrThrow(COL_SELLER_PHONE));

                flatModel model = new flatModel(flatno, floorno, townname, size, demand, sellername, sellerphone);
                models.add(model);
            } while (cr.moveToNext());
        }

        cr.close();
        sq.close();
        return models;
    }

    public List<flatModel> searchFlat(int flatNo) {
        List<flatModel> models = new ArrayList<>();
        SQLiteDatabase sq = this.getReadableDatabase();
        Cursor cr = sq.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COL_FLAT_NO + " = ?",
                new String[]{String.valueOf(flatNo)});

        if (cr.moveToFirst()) {
            do {
                int flatno = cr.getInt(cr.getColumnIndexOrThrow(COL_FLAT_NO));
                int floorno = cr.getInt(cr.getColumnIndexOrThrow(COL_FLOOR_NO));
                String townname = cr.getString(cr.getColumnIndexOrThrow(COL_TOWN_NAME));
                String size = cr.getString(cr.getColumnIndexOrThrow(COL_FLAT_SIZE));
                double demand = cr.getDouble(cr.getColumnIndexOrThrow(COL_FLAT_DEMAND));
                String sellername = cr.getString(cr.getColumnIndexOrThrow(COL_SELLER_NAME));
                String sellerphone = cr.getString(cr.getColumnIndexOrThrow(COL_SELLER_PHONE));

                flatModel model = new flatModel(flatno, floorno, townname, size, demand, sellername, sellerphone);
                models.add(model);
            } while (cr.moveToNext());
        }

        cr.close();
        sq.close();
        return models;

    }
}