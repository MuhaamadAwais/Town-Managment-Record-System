package com.example.townmanagment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.hardware.lights.LightsManager;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class dealerDataBase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME="dealers";
    private static final int VERSION=1;
    private static final String TABLE_NAME="dealer";
    private static final String COL_DEALER_ID="id";
    private static final String COL_DEALER_NAME="name";
    private static final String COL_DEALER_CNIC="cnic";
    private static final String COL_DEALER_ADDRESS="address";
    private static final String COL_DEALER_PHONE="phone";
    private static final String COL_DEALER_TOWN_ASSIGNED="town_assigned";
    private static final String COL_DEALER_TOWN_DATE="date";

    public dealerDataBase(@Nullable Context context) {
        super(context, DATABASE_NAME, null , VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String db = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_DEALER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_DEALER_NAME + " TEXT NOT NULL, " +
                COL_DEALER_CNIC + " TEXT, " +
                COL_DEALER_PHONE + " TEXT, " +
                COL_DEALER_ADDRESS + " TEXT, " +
                COL_DEALER_TOWN_ASSIGNED + " TEXT, " +
                COL_DEALER_TOWN_DATE + " TEXT)";
        sqLiteDatabase.execSQL(db);
    }


    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
      sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
    }
    public boolean insertDealer(dealerModel model){
        SQLiteDatabase db=this.getReadableDatabase();
        ContentValues contentValues=new ContentValues();
        contentValues.put(COL_DEALER_NAME,model.getName());
        contentValues.put(COL_DEALER_CNIC,model.getCnic());
        contentValues.put(COL_DEALER_PHONE,model.getPhone());
        contentValues.put(COL_DEALER_ADDRESS,model.getAddress());
        contentValues.put(COL_DEALER_TOWN_ASSIGNED,model.getAssignedTown());
        contentValues.put(COL_DEALER_TOWN_DATE,model.getAddedDate());
      long result=db.insert(TABLE_NAME,null,contentValues);
        return result !=-1;
    }
    public List<dealerModel> getAllDealer() {
        List<dealerModel> dealerList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_DEALER_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_NAME));
                String cnic = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_CNIC));
                String phone = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_PHONE));
                String address = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_ADDRESS));
                String townAssigned = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_TOWN_ASSIGNED));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_TOWN_DATE));

                dealerModel model = new dealerModel(id, name, cnic, phone, address, townAssigned, date);
                dealerList.add(model);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return dealerList;
    }
public List<dealerModel> SearchDealer(String Keyword){
        List<dealerModel> models=new ArrayList<>();
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor cursor=db.rawQuery(" SELECT * FROM  dealer WHERE name  LIKE ?",
                new String[]{"%" +Keyword+ "%"}
        );
    if (cursor.moveToFirst()) {
        do {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_DEALER_ID));
            String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_NAME));
            String cnic = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_CNIC));
            String phone = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_PHONE));
            String address = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_ADDRESS));
            String townAssigned = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_TOWN_ASSIGNED));
            String date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DEALER_TOWN_DATE));

            dealerModel model = new dealerModel(id, name, cnic, phone, address, townAssigned, date);
            models.add(model);
        } while (cursor.moveToNext());
    }

    cursor.close();
    return models;
}
public int UpDateDealers(){
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor cursor=db.rawQuery("SELECT COUNT (*) FROM dealer",null );
        int count=0;
        if (cursor.moveToFirst()){
            count=cursor.getInt(0);
        }
        cursor.close();
        return count;
}
}