package Gym;
import java.sql.Date; 

public class Miembro {

    private int id_miembro;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private Date fecha_registro;
    private Date fecha_fin_membresia;

    public Miembro() {
    }

    public int getId_miembro() {
        return id_miembro;
    }

    public void setId_miembro(int id_miembro) {
        this.id_miembro = id_miembro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Date fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public Date getFecha_fin_membresia() {
        return fecha_fin_membresia;
    }

    public void setFecha_fin_membresia(Date fecha_fin_membresia) {
        this.fecha_fin_membresia = fecha_fin_membresia;
    }
}