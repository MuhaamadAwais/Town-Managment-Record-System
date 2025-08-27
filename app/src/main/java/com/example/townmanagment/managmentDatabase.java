package com.example.townmanagment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class managmentDatabase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "managments.db";
    private static final int VERSION = 1;
    private static final String TABLE_NAME = "management";

    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_SALARY = "salary";

    private static final String COL_CNICNUMBER = "cnic";
    private static final String COL_CONTACT = "contact";
    private static final String COL_EMAILADDRESS = "emailaddress";
    private static final String COL_ADDRESS = "address";
    private static final String COL_SUPERVISOR = "supervisor";
    private static final String COL_ROLE = "role";
    private static final String COL_DEPARTMENT = "department";
    private static final String COL_SHIFT = "shift";
    public managmentDatabase(@Nullable Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT, " +
                COL_SALARY+ "TEXT,"+
                COL_CNICNUMBER + " TEXT, " +
                COL_CONTACT + " TEXT, " +
                COL_EMAILADDRESS + " TEXT, " +
                COL_ADDRESS + " TEXT, " +
                COL_SUPERVISOR + " TEXT, " +
                COL_ROLE + " TEXT, " +
                COL_DEPARTMENT + " TEXT, " +
                COL_SHIFT + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
    public boolean insertManagement(managmentModel model) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, model.getName());
        values.put(COL_SALARY,model.getSalary());
        values.put(COL_CNICNUMBER, model.getCNICNUMBER());
        values.put(COL_CONTACT, model.getCONTACTNUMBER());
        values.put(COL_EMAILADDRESS, model.getEMAILADDRESS());
        values.put(COL_ADDRESS, model.getADDRESS());
        values.put(COL_SUPERVISOR, model.getSUPERVISOR());
        values.put(COL_ROLE, model.getROLE());
        values.put(COL_DEPARTMENT, model.getDEPARTMENT());
        values.put(COL_SHIFT, model.getSHIFT());

        long result = db.insert(TABLE_NAME, null, values);
        db.close();
        return result != -1; // ✅ Fix here
    }

    public ArrayList<managmentModel> fetchmanagement() {
        ArrayList<managmentModel> models = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                managmentModel model = new managmentModel(
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SALARY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAILADDRESS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ADDRESS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SUPERVISOR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ROLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DEPARTMENT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SHIFT)),
                        Long.parseLong(cursor.getString(cursor.getColumnIndexOrThrow(COL_CNICNUMBER))),
                        Long.parseLong(cursor.getString(cursor.getColumnIndexOrThrow(COL_CONTACT)))
                );
                models.add(model);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return models;
    }
}
