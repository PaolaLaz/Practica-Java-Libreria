package Lazcano;

public class Entidad {
    
    private String id, nombre, descripcion, autor;
    //private double costo;
    private int año;
    private String disponibilidad;
    
    public Entidad(){
        
    }
    public Entidad(String id, String nombre, String descripcion, String autor, /*double costo,*/ int año, String disponibilidad) {
        this.id = id;
        this.nombre = nombre;
        //this.descripcion = descripcion;
        //this.costo = costo;
        this.año = año;
        this.disponibilidad = disponibilidad;
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /*public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }*/

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

}
