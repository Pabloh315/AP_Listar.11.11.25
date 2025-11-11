package com.tuempresa.ap_listar;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class DBSalar extends SQLiteOpenHelper {
    public DBSalar(@Nullable Context context) {
        super(context, "DBSalar", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE roles("+
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT UNIQUE NOT NULL, " +
                "descripcion TEXT)");


        db.execSQL("CREATE TABLE usuarios(" +
                    "id INTRGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "apellido TEXT," +
                "correo TEXT UNIQUE," +
                "contrasena TEXT," +
                "telefono TEXT," +
                "fecha_nac TEXT," +
                "verificado INTEGER DEFAULT 0," +
                "rol_id INTEGER," +
                "FOREIGN KEY (rol_id) REFERENCES roles(id))");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }

    public boolean insertarRol(String nombre, String descripcion){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("descripcion", descripcion);

        long resultado = db.insert("roles", null, values);
        return resultado != -1;
    }

    public ArrayList<Rol> obtenerRoles(){
        ArrayList<Rol> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM roles", null);

        if (cursor.moveToFirst()){
            do {
                Rol rol = new Rol();
                rol.setId(cursor.getInt(0));
                rol.setNombre(cursor.getString(1));
                rol.setDescripcion(cursor.getString(2));
                lista.add(rol);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }


}
