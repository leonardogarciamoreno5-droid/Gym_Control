package Gym;

import java.sql.Timestamp;

public class Asistencia {
    
    private int id_asistencia;
    private int id_miembro_fk;
    private Timestamp fecha_hora_ingreso;

    // Getters y Setters
    public int getId_asistencia() {
        return id_asistencia;
    }

    public void setId_asistencia(int id_asistencia) {
        this.id_asistencia = id_asistencia;
    }

    public int getId_miembro_fk() {
        return id_miembro_fk;
    }

    public void setId_miembro_fk(int id_miembro_fk) {
        this.id_miembro_fk = id_miembro_fk;
    }

    public Timestamp getFecha_hora_ingreso() {
        return fecha_hora_ingreso;
    }

    public void setFecha_hora_ingreso(Timestamp fecha_hora_ingreso) {
        this.fecha_hora_ingreso = fecha_hora_ingreso;
    }
}