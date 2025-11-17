package com.example.ac_;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(@Nullable Context context)
    {
        super(context, "Productos.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //Nueva Tabla Usuarios
        db.execSQL("CREATE TABLE productos(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT, " +
                "descripcion TEXT, " +
                "precio DECIMAL, " +
                "stock INTEGER, " +
                "unidadMedida TEXT, " +
                "fecha_venc DATE, " +
                "estado TEXT, " +
                "categoria TEXT, " +
                "id_categoria, " +
                "FOREIGN KEY(id_categoria) REFERENCES roles(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
