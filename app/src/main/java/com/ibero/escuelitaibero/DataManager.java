package com.ibero.escuelitaibero;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;

public class DataManager {
    private Context contexto;
    private DBHelper dbHelper;
    private SQLiteDatabase miBase;

    public DataManager(Context contexto) {
        this.contexto = contexto;
        dbHelper = new DBHelper(contexto);
        miBase = dbHelper.getWritableDatabase();
    }

    public void abrir() {
        miBase = dbHelper.getWritableDatabase();
    }

    public void cerrar() {
        miBase.close();
    }

    public void borrarBase() {
        dbHelper.onUpgrade(miBase, 1, 1);
    }

    // ========== MÉTODOS PARA ALUMNOS ==========

    public long guardarAlumno(Alumno alumno) {
        ContentValues valores = new ContentValues();
        valores.put("nombre", alumno.getNombre());
        valores.put("apellido_paterno", alumno.getApellidoPaterno());
        valores.put("apellido_materno", alumno.getApellidoMaterno());
        valores.put("fecha_nacimiento", alumno.getFechaNacimiento());
        valores.put("sexo", alumno.getSexo());
        return miBase.insert("alumnos", null, valores);
    }

    public ArrayList<Alumno> leerAlumnos() {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        String[] columnas = {"matricula", "nombre", "apellido_paterno",
                "apellido_materno", "fecha_nacimiento", "sexo"};

        Cursor cursor = miBase.query("alumnos", columnas, null, null,
                null, null, "apellido_paterno, nombre");

        while (cursor.moveToNext()) {
            Alumno alumno = new Alumno();
            alumno.setMatricula(cursor.getInt(0));
            alumno.setNombre(cursor.getString(1));
            alumno.setApellidoPaterno(cursor.getString(2));
            alumno.setApellidoMaterno(cursor.getString(3));
            alumno.setFechaNacimiento(cursor.getString(4));
            alumno.setSexo(cursor.getString(5));
            alumnos.add(alumno);
        }
        cursor.close();
        return alumnos;
    }

    public int actualizarAlumno(Alumno alumno) {
        ContentValues valores = new ContentValues();
        valores.put("nombre", alumno.getNombre());
        valores.put("apellido_paterno", alumno.getApellidoPaterno());
        valores.put("apellido_materno", alumno.getApellidoMaterno());
        valores.put("fecha_nacimiento", alumno.getFechaNacimiento());
        valores.put("sexo", alumno.getSexo());

        return miBase.update("alumnos", valores, "matricula = ?",
                new String[]{String.valueOf(alumno.getMatricula())});
    }

    public int eliminarAlumno(int matricula) {
        return miBase.delete("alumnos", "matricula = ?",
                new String[]{String.valueOf(matricula)});
    }

    // ========== MÉTODOS PARA MATERIAS ==========

    public long guardarMateria(Materia materia) {
        ContentValues valores = new ContentValues();
        valores.put("clave", materia.getClave());
        valores.put("nombre", materia.getNombre());
        valores.put("creditos", materia.getCreditos());
        return miBase.insert("materias", null, valores);
    }

    public ArrayList<Materia> leerMaterias() {
        ArrayList<Materia> materias = new ArrayList<>();
        String[] columnas = {"clave", "nombre", "creditos"};

        Cursor cursor = miBase.query("materias", columnas, null, null,
                null, null, "nombre");

        while (cursor.moveToNext()) {
            Materia materia = new Materia();
            materia.setClave(cursor.getString(0));
            materia.setNombre(cursor.getString(1));
            materia.setCreditos(cursor.getInt(2));
            materias.add(materia);
        }
        cursor.close();
        return materias;
    }

    public int actualizarMateria(Materia materia) {
        ContentValues valores = new ContentValues();
        valores.put("nombre", materia.getNombre());
        valores.put("creditos", materia.getCreditos());

        // No actualizamos la clave porque es la llave primaria
        return miBase.update("materias", valores, "clave = ?",
                new String[]{materia.getClave()});
    }

    public int eliminarMateria(String clave) {
        return miBase.delete("materias", "clave = ?", new String[]{clave});
    }

    // ========== MÉTODOS PARA CALIFICACIONES ==========

    public long guardarCalificacion(Calificacion calificacion) {
        ContentValues valores = new ContentValues();
        valores.put("alumno", calificacion.getAlumno());
        valores.put("materia", calificacion.getMateria());
        valores.put("calificacion", calificacion.getCalificacion());
        valores.put("fecha", calificacion.getFecha());
        return miBase.insert("calificaciones", null, valores);
    }

    public ArrayList<Calificacion> leerCalificaciones() {
        ArrayList<Calificacion> calificaciones = new ArrayList<>();
        String[] columnas = {"alumno", "materia", "calificacion", "fecha"};

        Cursor cursor = miBase.query("calificaciones", columnas, null, null,
                null, null, "alumno");

        while (cursor.moveToNext()) {
            Calificacion cal = new Calificacion();
            cal.setAlumno(cursor.getInt(0));
            cal.setMateria(cursor.getString(1));
            cal.setCalificacion(cursor.getFloat(2));
            cal.setFecha(cursor.getString(3));
            calificaciones.add(cal);
        }
        cursor.close();
        return calificaciones;
    }

    public ArrayList<Calificacion> leerCalificacionesPorAlumno(int matricula) {
        ArrayList<Calificacion> calificaciones = new ArrayList<>();
        String[] columnas = {"alumno", "materia", "calificacion", "fecha"};

        Cursor cursor = miBase.query("calificaciones", columnas,
                "alumno = ?", new String[]{String.valueOf(matricula)},
                null, null, "materia");

        while (cursor.moveToNext()) {
            Calificacion cal = new Calificacion();
            cal.setAlumno(cursor.getInt(0));
            cal.setMateria(cursor.getString(1));
            cal.setCalificacion(cursor.getFloat(2));
            cal.setFecha(cursor.getString(3));
            calificaciones.add(cal);
        }
        cursor.close();
        return calificaciones;
    }
}