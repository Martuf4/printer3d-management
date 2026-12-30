package ejercicio6;

import java.util.ArrayList;

public class PiezaExclusiva extends Pieza {
    private double costoExclusividad;

    public PiezaExclusiva(String n, String d, double cant, String c, int t, double costo) {
        super(n, d, cant, c, t);
        this.costoExclusividad = costo;
    }

    @Override 
    public ArrayList<Pieza> busquedaPorCondicion(Condicion c) {
        ArrayList<Pieza> result = new ArrayList<>();
        return result;
    }

    @Override 
    public double getCosto() {
        return super.getCosto() + this.costoExclusividad;
    }
}
