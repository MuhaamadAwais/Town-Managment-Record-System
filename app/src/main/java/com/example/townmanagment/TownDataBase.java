package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
public class TownDataBase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "TownDB";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_TOWNS = "towns";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_LOCATION = "location";
    public static final String COLUMN_IMAGE_PATH = "image_path";
    public static final String COLUMN_TOTAL_PLOTS = "total_plots";

    public TownDataBase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_TOWNS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_NAME + " TEXT,"
                + COLUMN_LOCATION + " TEXT,"
                + COLUMN_IMAGE_PATH + " TEXT,"
                + COLUMN_TOTAL_PLOTS + " INTEGER)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TOWNS);
        onCreate(db);
    }


    public long insertTown(String name, String location, String imagePath, int totalPlots) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_LOCATION, location);
        values.put(COLUMN_IMAGE_PATH, imagePath);
        values.put(COLUMN_TOTAL_PLOTS, totalPlots);
        long result = db.insert(TABLE_TOWNS, null, values);
        db.close();
        return result;
    }



    public List<Town> getAllTowns() {
        List<Town> townList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TOWNS, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                String location = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION));
                String imagePath = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_PATH));
                int totalPlots = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_PLOTS));

                Town town = new Town(id, name, location, imagePath, totalPlots);
                townList.add(town);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return townList;
    }

    public List<Town> searchTownsByName(String keyword) {
        List<Town> townList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM towns WHERE name LIKE ?",
                new String[]{"%" + keyword + "%"}
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
                String imagePath = cursor.getString(cursor.getColumnIndexOrThrow("image_path"));
                int totalPlots = cursor.getInt(cursor.getColumnIndexOrThrow("total_plots"));

                townList.add(new Town(id, name, location, imagePath, totalPlots));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return townList;
    }

    public int getTownCount(){
        SQLiteDatabase sqLiteDatabase=this.getReadableDatabase();
        Cursor cursor=sqLiteDatabase.rawQuery("SELECT COUNT (*) FROM towns",null );
    int count=0;
    if (cursor.moveToFirst()){
        count=cursor.getInt(0);
    }
    cursor.close();
    return  count;
    }


}
