package ejercicio6;

public class PiezaCondicionada extends PiezaCompuesta {
    private Condicion cond;

    public PiezaCondicionada(String n, String d, int extP, int extT, Condicion c) {
        super(n, d, extP, extT);
        this.cond = c;
    }

    @Override 
    public void agregarPiezas(ElementoImpresion el) {
        if(this.cond.cumple(el)) {
            super.agregarPiezas(el);
        }
    }
}
