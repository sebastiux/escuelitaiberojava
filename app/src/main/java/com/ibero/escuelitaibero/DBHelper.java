package com.ibero.escuelitaibero;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "escuelita.db";
    private static final int VERSION_BD = 1;

    // Tabla Alumnos
    private static final String CREAR_TABLA_ALUMNOS =
            "CREATE TABLE alumnos(" +
                    "matricula INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nombre VARCHAR(100) NOT NULL, " +
                    "apellido_paterno VARCHAR(100) NOT NULL, " +
                    "apellido_materno VARCHAR(100), " +
                    "fecha_nacimiento DATE, " +
                    "sexo CHAR)";

    // Tabla Materias
    private static final String CREAR_TABLA_MATERIAS =
            "CREATE TABLE materias(" +
                    "clave CHAR(5) PRIMARY KEY, " +
                    "nombre VARCHAR(100), " +
                    "creditos INT DEFAULT 10)";

    // Tabla Calificaciones
    private static final String CREAR_TABLA_CALIFICACIONES =
            "CREATE TABLE calificaciones(" +
                    "alumno INT, " +
                    "materia CHAR(5), " +
                    "calificacion FLOAT, " +
                    "fecha DATE, " +
                    "PRIMARY KEY (alumno, materia), " +
                    "FOREIGN KEY (alumno) REFERENCES alumnos(matricula), " +
                    "FOREIGN KEY (materia) REFERENCES materias(clave))";

    public DBHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREAR_TABLA_ALUMNOS);
        db.execSQL(CREAR_TABLA_MATERIAS);
        db.execSQL(CREAR_TABLA_CALIFICACIONES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS calificaciones");
        db.execSQL("DROP TABLE IF EXISTS materias");
        db.execSQL("DROP TABLE IF EXISTS alumnos");
        onCreate(db);
    }
}