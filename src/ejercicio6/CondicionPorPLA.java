package ejercicio6;

public class CondicionPorPLA extends Condicion {
    private double cantPLA;

    public CondicionPorPLA(double cant) {
        super();
        this.cantPLA = cant;
    }

    public boolean cumple(ElementoImpresion el) {
        return el.getCantPLA() < this.cantPLA;
    }
}
