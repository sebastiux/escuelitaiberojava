package com.ibero.escuelitaibero;

public class Calificacion {
    private int alumno;
    private String materia;
    private float calificacion;
    private String fecha;

    public Calificacion() {
    }

    public Calificacion(int alumno, String materia, float calificacion, String fecha) {
        this.alumno = alumno;
        this.materia = materia;
        this.calificacion = calificacion;
        this.fecha = fecha;
    }

    public int getAlumno() {
        return alumno;
    }

    public void setAlumno(int alumno) {
        this.alumno = alumno;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public float getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(float calificacion) {
        this.calificacion = calificacion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Alumno: " + alumno + " - Materia: " + materia + " - Cal: " + calificacion;
    }
}