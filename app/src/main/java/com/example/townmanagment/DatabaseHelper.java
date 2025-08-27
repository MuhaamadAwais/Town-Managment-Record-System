package com.example.townmanagment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "SecurityDatabase.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "SecurityStaff";

    private static final String COL_NAME = "name";
    private static final String COL_FATHER_NAME = "fatherName";
    private static final String COL_PERMANENT_ADDRESS = "permanentAddress";
    private static final String COL_CURRENT_ADDRESS = "currentAddress";
    private static final String COL_AREA = "area";
    private static final String COL_TIME = "time";
    private static final String COL_SHIFT = "shift";
    private static final String COL_CNIC = "cnic";
    private static final String COL_CONTACT = "contact";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + "("
                + COL_NAME + " TEXT,"
                + COL_FATHER_NAME + " TEXT,"
                + COL_PERMANENT_ADDRESS + " TEXT,"
                + COL_CURRENT_ADDRESS + " TEXT,"
                + COL_AREA + " TEXT,"
                + COL_TIME + " TEXT,"
                + COL_SHIFT + " TEXT,"
                + COL_CNIC + " INTEGER,"
                + COL_CONTACT + " INTEGER)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public boolean insertData(securityModel model) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_NAME, model.getName());
        values.put(COL_FATHER_NAME, model.getFatherName());
        values.put(COL_PERMANENT_ADDRESS, model.getPermanentAddress());
        values.put(COL_CURRENT_ADDRESS, model.getCurrentAddress());
        values.put(COL_AREA, model.getArea());
        values.put(COL_TIME, model.getTime());
        values.put(COL_SHIFT, model.getShift());
        values.put(COL_CNIC, model.getCnic());
        values.put(COL_CONTACT, model.getContact());

        long result = db.insert(TABLE_NAME, null, values);
        return result != -1; // if -1, insertion failed
    }

    public ArrayList<securityModel> getAllData() {
        ArrayList<securityModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                securityModel model = new securityModel(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getLong(7),
                        cursor.getLong(8)
                );
                list.add(model);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
