package com.tuapp.listviewsqlitedemo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "demo.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE = "entries";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE " + TABLE + " (" +
                        COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_NAME + " TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    // INSERT
    public void insert(String name) {
        getWritableDatabase().execSQL(
                "INSERT INTO " + TABLE + "(" + COL_NAME + ") VALUES(?)",
                new Object[]{name}
        );
    }

    // SELECT
    public ArrayList<String> getAll() {
        ArrayList<String> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT * FROM " + TABLE, null
        );

        while (c.moveToNext()) {
            list.add(c.getString(c.getColumnIndexOrThrow(COL_NAME)));
        }

        c.close();
        return list;
    }

    // UPDATE
    public void update(String oldName, String newName) {
        getWritableDatabase().execSQL(
                "UPDATE " + TABLE + " SET " + COL_NAME + "=? WHERE " + COL_NAME + "=?",
                new Object[]{newName, oldName}
        );
    }

    // DELETE
    public void delete(String name) {
        getWritableDatabase().execSQL(
                "DELETE FROM " + TABLE + " WHERE " + COL_NAME + "=?",
                new Object[]{name}
        );
    }
}
