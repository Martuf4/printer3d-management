package ejercicio6;

public class CondicionPorTiempo extends Condicion{
    private int tiempo;

    public CondicionPorTiempo(int t) {
        super();
        this.tiempo = t;
    }

    public boolean cumple(ElementoImpresion el) {
        return el.getTiempo() > this.tiempo;
    }
}
