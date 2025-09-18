package com.example.app_gastospersonales;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.HashMap;
import java.util.Map;

public class BaseDatos extends SQLiteOpenHelper {

    private static final String TAG = "BaseDatos";
    private static final String DATABASE_NAME = "finanzas.db";
    private static final int DATABASE_VERSION = 2;

    public BaseDatos(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla usuarios
        String createTableUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "email TEXT PRIMARY KEY, " +
                "nombre TEXT NOT NULL, " +
                "password TEXT NOT NULL)";
        db.execSQL(createTableUsuarios);

        // Tabla movimientos
        String createTableMovimientos = "CREATE TABLE IF NOT EXISTS movimientos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tipo TEXT NOT NULL, " +           // Ingreso o Egreso
                "monto REAL NOT NULL, " +
                "categoria TEXT NOT NULL, " +
                "fecha TEXT NOT NULL)";
        db.execSQL(createTableMovimientos);

        Log.d(TAG, "onCreate: tablas creadas");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "onUpgrade: " + oldVersion + " -> " + newVersion);
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS movimientos");
        onCreate(db);
    }

    // -------------------- USUARIOS ------------------------
    public boolean insertarUsuario(String nombre, String email, String password) {
        SQLiteDatabase db = null;
        long result = -1;
        try {
            db = this.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("nombre", nombre);
            values.put("email", email);
            values.put("password", password);

            result = db.insert("usuarios", null, values);
        } catch (Exception e) {
            Log.e(TAG, "insertarUsuario error: " + e.getMessage(), e);
        } finally {
            if (db != null) db.close();
        }
        return result != -1;
    }

    public boolean validarUsuario(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor cursor = db.rawQuery(
                "SELECT * FROM usuarios WHERE email=? AND password=?",
                new String[]{email, password})) {
            return cursor.getCount() > 0;
        } catch (Exception e) {
            Log.e(TAG, "validarUsuario error: " + e.getMessage(), e);
            return false;
        }
    }

    // -------------------- MOVIMIENTOS ------------------------
    public boolean insertarMovimiento(String tipo, double monto, String categoria, String fecha) {
        SQLiteDatabase db = null;
        long result = -1;
        try {
            db = this.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("tipo", tipo);
            values.put("monto", monto);
            values.put("categoria", categoria);
            values.put("fecha", fecha);

            result = db.insert("movimientos", null, values);
            Log.d(TAG, "insertarMovimiento result: " + result +
                    " -> tipo:" + tipo + " monto:" + monto +
                    " categoria:" + categoria + " fecha:" + fecha);
        } catch (Exception e) {
            Log.e(TAG, "insertarMovimiento error: " + e.getMessage(), e);
        } finally {
            if (db != null) db.close();
        }
        return result != -1;
    }

    // -------------------- CONSULTAS PARA GRÁFICAS ------------------------
    /**
     * Obtiene los montos agrupados por categoría, filtrados por tipo (Ingreso/Egreso).
     * Retorna un Map con categoría -> monto total.
     */
    public Map<String, Float> obtenerTotalesPorCategoria(String tipo) {
        Map<String, Float> resultados = new HashMap<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT categoria, SUM(monto) as total " +
                "FROM movimientos WHERE tipo=? GROUP BY categoria";

        try (Cursor cursor = db.rawQuery(query, new String[]{tipo})) {
            while (cursor.moveToNext()) {
                String categoria = cursor.getString(0);
                float total = cursor.getFloat(1);
                resultados.put(categoria, total);
            }
        } catch (Exception e) {
            Log.e(TAG, "obtenerTotalesPorCategoria error: " + e.getMessage(), e);
        }

        return resultados;
    }
}


