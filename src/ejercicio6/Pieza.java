package ejercicio6;

import java.util.ArrayList;

public class Pieza extends ElementoImpresion{
    private double cantPLA;
    private String color;
    private int tiempo;

    public Pieza(String n, String d, double cant, String c, int t) {
        super(n, d);
        this.cantPLA = cant;
        this.color = c;
        this.tiempo = t;
    }

    public double getCantPLA() {
        return this.cantPLA;
    }

    public void setCantPLA(double cant) {
        this.cantPLA = cant;
    }

    public ArrayList<String> getColor() {
        ArrayList<String> result = new ArrayList<>();
        result.add(this.color.toUpperCase());
        return result;
    }

    public void setColor(String c) {
        this.color = c;
    }

    public int getTiempo() {
        return this.tiempo;
    }

    public void setTiempo(int t) {
        this.tiempo = t;
    }

    public int getCantPiezas() {
        return 1;
    }

    public ArrayList<Pieza> busquedaPorCondicion(Condicion c) {
        ArrayList<Pieza> result = new ArrayList<>();
        if(c.cumple(this)) {
            result.add(this);
        }
        return result;
    }

    


}
