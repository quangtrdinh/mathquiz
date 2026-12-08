package com.dinq.matchquiz.utils;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseAccess {
    private static DatabaseAccess instance;
    private SQLiteDatabase database;
    private SQLiteOpenHelper openHelper;

    private DatabaseAccess(Context context) {
        this.openHelper = new DatabaseOpenHelper(context);
    }

    public static DatabaseAccess getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseAccess(context);
        }
        return instance;
    }

    public void open() {
        this.database = this.openHelper.getWritableDatabase();
    }

    public void close() {
        SQLiteDatabase sQLiteDatabase = this.database;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
    }

    public List<Model> getRandomData(String tablename, String type) {
        SQLiteDatabase sQLiteDatabase = this.database;
        Cursor cur = sQLiteDatabase.rawQuery("select * from " + tablename + " where type = '" + type + "'  GROUP BY id ORDER BY Random() limit 15", (String[]) null);
        List<Model> item_data = new ArrayList<>();
        if (cur.getCount() == 0 || !cur.moveToFirst()) {
            cur.close();
            return item_data;
        }
        do {
            Model obj = new Model();
            obj.f61id = cur.getString(cur.getColumnIndex("id"));
            obj.number1 = cur.getString(cur.getColumnIndex("number1"));
            obj.number2 = cur.getString(cur.getColumnIndex("number2"));
            obj.op1 = cur.getString(cur.getColumnIndex("op1"));
            obj.op2 = cur.getString(cur.getColumnIndex("op2"));
            obj.op3 = cur.getString(cur.getColumnIndex("op3"));
            obj.op4 = cur.getString(cur.getColumnIndex("op4"));
            obj.sign = cur.getString(cur.getColumnIndex("sign"));
            obj.answer = cur.getString(cur.getColumnIndex("answer"));
            item_data.add(obj);
        } while (cur.moveToNext());
        cur.close();
        return item_data;
    }
}
