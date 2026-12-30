package ejercicio6;

import java.util.ArrayList;

public abstract class ElementoImpresion {
    private String nombre;
    private String descripcion;
    private static double precioPLA = 5;
    private static double precioSegundos = 10;

    public ElementoImpresion(String n, String d) {
        this.nombre = n;
        this.descripcion = d;
    }

    public static double getPrecioPLA() {
        return ElementoImpresion.precioPLA;
    }

    public static double getPrecioSegundos() {
        return ElementoImpresion.precioSegundos;
    }

    public static void setPrecioPLA(double pr) {
        ElementoImpresion.precioPLA = pr;
    }

    public static void setPrecioSegundos(double pr) {
        ElementoImpresion.precioSegundos = pr;
    }

    public abstract double getCantPLA();
    public abstract int getCantPiezas();
    public abstract int getTiempo();
    public abstract ArrayList<String> getColor();
    public abstract ArrayList<Pieza> busquedaPorCondicion(Condicion c);

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nom) {
        this.nombre = nom;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String desc) {
        this.descripcion = desc;
    }

    public double getCosto() {
        return (this.getCantPLA() * ElementoImpresion.getPrecioPLA()) + (this.getTiempo() * ElementoImpresion.getPrecioSegundos());
    }
}
