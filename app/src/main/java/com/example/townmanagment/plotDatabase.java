package com.example.townmanagment;

import android.adservices.adselection.SellerConfiguration;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.ContactsContract;

import androidx.annotation.Nullable;
import androidx.annotation.Size;

import java.util.ArrayList;
import java.util.List;

public class plotDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME="plots";
    private static final int VERSION=1;
    private static final String TABLE_NAME="plot";
    public static final String COLUMN_PLOT_NO = "plot_no";
    public static final String COLUMN_TOWN_NAME = "town_name";
    public static final String COLUMN_PLOT_SIZE = "plot_size";
    public static final String COLUMN_DEMAND = "demand";
    public static final String COLUMN_SELLER_NAME = "seller_name";
    public static final String COLUMN_SELLER_PHONE = "seller_phone";


    public plotDatabase(@Nullable Context context) {
        super(context,DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_PLOT_NO + " INTEGER PRIMARY KEY, " +
                COLUMN_TOWN_NAME + " TEXT, " +
                COLUMN_PLOT_SIZE + " INTEGER, " +
                COLUMN_DEMAND + " INTEGER, " +
                COLUMN_SELLER_NAME + " TEXT, " +
                COLUMN_SELLER_PHONE + " TEXT)";
        sqLiteDatabase.execSQL(createTable);


    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
       sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
    }

    public boolean insertPlot(String plotNo, String town, String size, String demand, String sellerName, String sellerPhone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PLOT_NO, Integer.parseInt(plotNo)); // convert to int
        values.put(COLUMN_TOWN_NAME, town);
        values.put(COLUMN_PLOT_SIZE, Integer.parseInt(size)); // convert to int
        values.put(COLUMN_DEMAND, Integer.parseInt(demand));  // convert to int
        values.put(COLUMN_SELLER_NAME, sellerName);
        values.put(COLUMN_SELLER_PHONE, sellerPhone);

        long result = db.insert(TABLE_NAME, null, values);
        return result != -1;
    }



    public List<plotModel> getAllPlots() {
        List<plotModel> plotList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                int plotNo = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PLOT_NO));
                String townName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TOWN_NAME));
                String plotSize = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PLOT_SIZE));
                int demand = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DEMAND));
                String sellerName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SELLER_NAME));
                String sellerPhone = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SELLER_PHONE));

                plotModel plot = new plotModel(plotNo, townName, plotSize, demand, sellerName, sellerPhone);
                plotList.add(plot);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return plotList;
    }

public List<plotModel> Searchplot(int plotNo){
        List<plotModel> models=new ArrayList<>();
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor cr=db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_PLOT_NO + " = ?",
                new String[]{String.valueOf(plotNo)});
      if (cr.moveToFirst()){
        int plotno=cr.getInt(cr.getColumnIndexOrThrow(COLUMN_PLOT_NO));
        String townname= cr.getString(cr.getColumnIndexOrThrow(COLUMN_TOWN_NAME));
        String size=cr.getString(cr.getColumnIndexOrThrow(COLUMN_PLOT_SIZE));
        int demand= cr.getInt(cr.getColumnIndexOrThrow(COLUMN_DEMAND));
        String sellername=cr.getString(cr.getColumnIndexOrThrow(COLUMN_SELLER_NAME));
        String sellerPhone=cr.getString(cr.getColumnIndexOrThrow(COLUMN_SELLER_PHONE));

        plotModel model=new plotModel(plotno,townname,size,demand,sellername,sellerPhone);
        models.add(model);
      }
      cr.close();
      db.close();
    return models;

    }

}
