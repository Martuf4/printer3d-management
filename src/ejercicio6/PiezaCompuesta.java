package ejercicio6;

import java.util.ArrayList;

public class PiezaCompuesta extends ElementoImpresion {
    private ArrayList<ElementoImpresion> piezas;
    private int extraPLA;
    private int extraTiempo;

    public PiezaCompuesta(String n, String d, int extP, int extT) {
        super(n, d);
        this.piezas = new ArrayList<>();
        this.extraPLA = extP;
        this.extraTiempo = extT;
    }

    public void agregarPiezas(ElementoImpresion el) {
        this.piezas.add(el);
    }

    public double getCantPLA() {
        double suma = 0;
        for(ElementoImpresion el : this.piezas) {
            suma += el.getCantPLA();
        }
        return suma += (this.extraPLA * getCantPiezas());
    }

    public int getCantPiezas() {
        int suma = 0;
        for(ElementoImpresion el : this.piezas) {
            suma += el.getCantPiezas();
        }
        return suma;
    }

    public int getTiempo() {
        int suma = 0;
        for(ElementoImpresion el : this.piezas) {
            suma += el.getTiempo();
        }
        return suma + this.extraTiempo;
    }

    public ArrayList<String> getColor() {
        ArrayList<String> result = new ArrayList<>();
        for(ElementoImpresion el : this.piezas) {
            for(String s : el.getColor()) {
                if(!result.contains(s)) {
                    result.add(s);
                }
            }
        }
        return result;
    }

    public ArrayList<Pieza> busquedaPorCondicion(Condicion c) {
        ArrayList<Pieza> result = new ArrayList<>();
        for(ElementoImpresion el : this.piezas) {
            result.addAll(el.busquedaPorCondicion(c));
        }
        return result;
    }

   
}
