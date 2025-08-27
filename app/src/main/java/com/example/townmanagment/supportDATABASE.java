package com.example.townmanagment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class supportDATABASE extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "callers.db";
    private static final int VERSION = 1;
    private static final String TABLE_NAME = "calls";

    // Column names
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_SALARY = "salary";
    private static final String COL_ADDRESS = "address";
    private static final String COL_SUPERVISOR = "supervisor";
    private static final String COL_SHIFT = "shift";
    private static final String COL_CNIC_NUMBER = "cnic";
    private static final String COL_CONTACT_NUMBER = "contact";
    private static final String COL_ASSIGN_NUMBER = "assign";

    public supportDATABASE(@Nullable Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT, "
                + COL_SALARY + " TEXT, "
                + COL_ADDRESS + " TEXT, "
                + COL_SUPERVISOR + " TEXT, "
                + COL_SHIFT + " TEXT, "
                + COL_CNIC_NUMBER + " INTEGER, "
                + COL_CONTACT_NUMBER + " INTEGER, "
                + COL_ASSIGN_NUMBER + " INTEGER)";
        sqLiteDatabase.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    // ✅ Insert supporter into database
    public boolean insertSupporter(supporter sup) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_NAME, sup.getName());
        cv.put(COL_SALARY, sup.getSalary());
        cv.put(COL_ADDRESS, sup.getADDRESS());
        cv.put(COL_SUPERVISOR, sup.getSUPERVISOR());
        cv.put(COL_SHIFT, sup.getSHIFT());
        cv.put(COL_CNIC_NUMBER, sup.getCNICNUMBER());
        cv.put(COL_CONTACT_NUMBER, sup.getCONTACTNUMBER());
        cv.put(COL_ASSIGN_NUMBER, sup.getAsginNumber());

        long result = db.insert(TABLE_NAME, null, cv);
        db.close();
        return result != -1; // return true if inserted successfully
    }

    // ✅ Fetch all supporters
    public ArrayList<supporter> getAllSupporters() {
        ArrayList<supporter> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                String salary = cursor.getString(cursor.getColumnIndexOrThrow(COL_SALARY));
                String address = cursor.getString(cursor.getColumnIndexOrThrow(COL_ADDRESS));
                String supervisor = cursor.getString(cursor.getColumnIndexOrThrow(COL_SUPERVISOR));
                String shift = cursor.getString(cursor.getColumnIndexOrThrow(COL_SHIFT));
                long cnic = cursor.getLong(cursor.getColumnIndexOrThrow(COL_CNIC_NUMBER));
                long contact = cursor.getLong(cursor.getColumnIndexOrThrow(COL_CONTACT_NUMBER));
                long assign = cursor.getLong(cursor.getColumnIndexOrThrow(COL_ASSIGN_NUMBER));

                supporter sup = new supporter(name, salary, address, supervisor, shift, cnic, contact, assign);
                list.add(sup);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }
}
