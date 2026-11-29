package Gym;

import java.sql.Timestamp;

public class Pago {
    
    private int id_pago;
    private int id_miembro_fk;
    private int id_plan_fk;
    private int id_usuario_fk;
    private double monto_pagado;
    private Timestamp fecha_pago; 

    public int getId_pago() {
        return id_pago;
    }

    public void setId_pago(int id_pago) {
        this.id_pago = id_pago;
    }

    public int getId_miembro_fk() {
        return id_miembro_fk;
    }

    public void setId_miembro_fk(int id_miembro_fk) {
        this.id_miembro_fk = id_miembro_fk;
    }

    public int getId_plan_fk() {
        return id_plan_fk;
    }

    public void setId_plan_fk(int id_plan_fk) {
        this.id_plan_fk = id_plan_fk;
    }

    public int getId_usuario_fk() {
        return id_usuario_fk;
    }

    public void setId_usuario_fk(int id_usuario_fk) {
        this.id_usuario_fk = id_usuario_fk;
    }

    public double getMonto_pagado() {
        return monto_pagado;
    }

    public void setMonto_pagado(double monto_pagado) {
        this.monto_pagado = monto_pagado;
    }

    public Timestamp getFecha_pago() {
        return fecha_pago;
    }

    public void setFecha_pago(Timestamp fecha_pago) {
        this.fecha_pago = fecha_pago;
    }
}