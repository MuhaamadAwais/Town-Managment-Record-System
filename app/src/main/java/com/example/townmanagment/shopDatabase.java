package com.example.townmanagment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public  class shopDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME="shops";
    private static final int VERSION=1;
    private static final String TABLE_NAME="shop";
    public static final String COLUMN_SHOP_NO = "shop_no";
    public static final String COLUMN_TOWN_NAME = "town_name";
    public static final String COLUMN_SHOP_SIZE = "shop_size";
    public static final String COLUMN_DEMAND = "demand";
    public static final String COLUMN_SELLER_NAME = "seller_name";
    public static final String COLUMN_SELLER_PHONE = "seller_phone";

    public shopDatabase(@Nullable Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_SHOP_NO + " INTEGER PRIMARY KEY, " +
                COLUMN_TOWN_NAME + " TEXT, " +
                 COLUMN_SHOP_SIZE+ " INTEGER, " +
                COLUMN_DEMAND + " INTEGER, " +
                COLUMN_SELLER_NAME + " TEXT, " +
                COLUMN_SELLER_PHONE + " TEXT)";
       sqLiteDatabase.execSQL(createTable);

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
       sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " +TABLE_NAME);
       onCreate(sqLiteDatabase);
    }
    public boolean insertSHOP(String plotNo, String town, String size, String demand, String sellerName, String sellerPhone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SHOP_NO, Integer.parseInt(plotNo)); // convert to int
        values.put(COLUMN_TOWN_NAME, town);
        values.put(COLUMN_SHOP_SIZE, Integer.parseInt(size)); // convert to int
        values.put(COLUMN_DEMAND, Integer.parseInt(demand));  // convert to int
        values.put(COLUMN_SELLER_NAME, sellerName);
        values.put(COLUMN_SELLER_PHONE, sellerPhone);

        long result = db.insert(TABLE_NAME, null, values);
        return result != -1;
    }
    public List<shopModel> getAllshops() {
        List<shopModel> plotList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                int shopNo = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SHOP_NO));
                String townName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TOWN_NAME));
                String shopSize = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SHOP_SIZE));
                int demand = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DEMAND));
                String sellerName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SELLER_NAME));
                String sellerPhone = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SELLER_PHONE));

                shopModel plot = new shopModel(shopNo, townName, shopSize, demand, sellerName, sellerPhone);
                plotList.add(plot);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return plotList;
    }
    public List<shopModel> searchShop(int ShopNumber){
        List<shopModel> models=new ArrayList<>();
        SQLiteDatabase sqLiteDatabase=this.getReadableDatabase();
        Cursor cursor = sqLiteDatabase.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_SHOP_NO + " LIKE ?",
                new String[]{String.valueOf(ShopNumber)} );
        if (cursor.moveToFirst()) {
            do {
                int shopNo = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SHOP_NO));
                String townName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TOWN_NAME));
                String shopSize = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SHOP_SIZE));
                int demand = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DEMAND));
                String sellerName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SELLER_NAME));
                String sellerPhone = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SELLER_PHONE));

                shopModel model = new shopModel(shopNo, townName, shopSize, demand, sellerName, sellerPhone);
                models.add(model);
            } while (cursor.moveToNext());
        }

        cursor.close();
        sqLiteDatabase.close();
        return models;

    }
}
