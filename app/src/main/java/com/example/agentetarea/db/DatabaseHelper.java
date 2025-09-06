package com.example.agentetarea.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.agentetarea.models.Hobby;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "jobicat.db";
    private static final int DATABASE_VERSION = 1;

    // Tabla Hobbies
    public static final String TABLE_HOBBIES = "hobbies";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_NIVEL_DIFICULTAD = "nivel_dificultad";
    public static final String COLUMN_FECHA_REGISTRO = "fecha_registro";

    private static final String CREATE_TABLE_HOBBIES =
        "CREATE TABLE " + TABLE_HOBBIES + "(" +
        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
        COLUMN_NOMBRE + " TEXT NOT NULL, " +
        COLUMN_NIVEL_DIFICULTAD + " TEXT NOT NULL, " +
        COLUMN_FECHA_REGISTRO + " TEXT" +
        ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_HOBBIES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HOBBIES);
        onCreate(db);
    }

    // Métodos CRUD
    public long insertHobby(Hobby hobby) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, hobby.getNombre());
        values.put(COLUMN_NIVEL_DIFICULTAD, hobby.getNivelDificultad());
        values.put(COLUMN_FECHA_REGISTRO, formatDate(hobby.getFechaRegistro()));

        return db.insert(TABLE_HOBBIES, null, values);
    }

    public List<Hobby> getAllHobbies() {
        List<Hobby> hobbies = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_HOBBIES;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Hobby hobby = new Hobby();
                hobby.setId(cursor.getLong(cursor.getColumnIndex(COLUMN_ID)));
                hobby.setNombre(cursor.getString(cursor.getColumnIndex(COLUMN_NOMBRE)));
                hobby.setNivelDificultad(cursor.getString(cursor.getColumnIndex(COLUMN_NIVEL_DIFICULTAD)));
                try {
                    hobby.setFechaRegistro(parseDate(cursor.getString(cursor.getColumnIndex(COLUMN_FECHA_REGISTRO))));
                } catch (ParseException e) {
                    hobby.setFechaRegistro(new Date());
                }
                hobbies.add(hobby);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return hobbies;
    }

    public int updateHobby(Hobby hobby) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, hobby.getNombre());
        values.put(COLUMN_NIVEL_DIFICULTAD, hobby.getNivelDificultad());
        values.put(COLUMN_FECHA_REGISTRO, formatDate(hobby.getFechaRegistro()));

        return db.update(TABLE_HOBBIES, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(hobby.getId())});
    }

    public void deleteHobby(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HOBBIES, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    private String formatDate(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return sdf.format(date);
    }

    private Date parseDate(String dateStr) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return sdf.parse(dateStr);
    }
}
