package com.example.townmanagment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class homeDatabase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "homes.db";
    private static final int VERSION = 1;
    private static final String TABLE_NAME = "home";

    private static final String COL_HOME_NO = "HomeNo";
    private static final String COL_TOWN_NAME = "TownNamePlot";
    private static final String COL_PURSHION = "Purshion";
    private static final String COL_SIZE = "Size";
    private static final String COL_DEMAND = "Demand";
    private static final String COL_SELLER_NAME = "SellerName";
    private static final String COL_PHONE_NO = "PhoneNo";

    public homeDatabase(@Nullable Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_HOME_NO + " INTEGER PRIMARY KEY, " +
                COL_TOWN_NAME + " TEXT, " +
                COL_PURSHION + " TEXT, " +
                COL_SIZE + " TEXT, " +
                COL_DEMAND + " INTEGER, " +
                COL_SELLER_NAME + " TEXT, " +
                COL_PHONE_NO + " TEXT)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ✅ Insert home
    public boolean insertHome(homeModel home) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_HOME_NO, home.getHomeNo());
        values.put(COL_TOWN_NAME, home.getTownNamePlot());
        values.put(COL_PURSHION, home.getPortion());
        values.put(COL_SIZE, home.getSize());
        values.put(COL_DEMAND, home.getDemand());
        values.put(COL_SELLER_NAME, home.getSellerName());
        values.put(COL_PHONE_NO, home.getPhoneNo());

        long result = db.insertWithOnConflict(TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
        db.close();
        return result != -1;
    }

    // ✅ Get all homes
    public List<homeModel> getAllHomes() {
        List<homeModel> homeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                int homeNo = cursor.getInt(cursor.getColumnIndexOrThrow(COL_HOME_NO));
                String townName = cursor.getString(cursor.getColumnIndexOrThrow(COL_TOWN_NAME));
                String purshion = cursor.getString(cursor.getColumnIndexOrThrow(COL_PURSHION));
                String size = cursor.getString(cursor.getColumnIndexOrThrow(COL_SIZE));
                double demand = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_DEMAND));
                String sellerName = cursor.getString(cursor.getColumnIndexOrThrow(COL_SELLER_NAME));
                String phoneNo = cursor.getString(cursor.getColumnIndexOrThrow(COL_PHONE_NO));

                homeModel home = new homeModel(homeNo, townName, purshion, size, demand, sellerName, phoneNo);
                homeList.add(home);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return homeList;
    }

    public List<homeModel> SearchHome(int homeNo) {
        ArrayList<homeModel> models = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COL_HOME_NO + " = ?",
                new String[]{String.valueOf(homeNo)});

        if (cursor.moveToFirst()) {
            int HomeNo = cursor.getInt(cursor.getColumnIndexOrThrow(COL_HOME_NO));
            String TownName = cursor.getString(cursor.getColumnIndexOrThrow(COL_TOWN_NAME));
            String Portion = cursor.getString(cursor.getColumnIndexOrThrow(COL_PURSHION));
            String Size = cursor.getString(cursor.getColumnIndexOrThrow(COL_SIZE));
            int Demand = cursor.getInt(cursor.getColumnIndexOrThrow(COL_DEMAND));
            String sellerName = cursor.getString(cursor.getColumnIndexOrThrow(COL_SELLER_NAME));
            String sellerPhone = cursor.getString(cursor.getColumnIndexOrThrow(COL_PHONE_NO));

            homeModel model = new homeModel(HomeNo, TownName, Portion, Size, Demand, sellerName, sellerPhone);
            models.add(model);
        }

        cursor.close();
        db.close();
        return models;
    }
}
