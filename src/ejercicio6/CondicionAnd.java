package ejercicio6;

public class CondicionAnd extends Condicion {
    private Condicion cond1;
    private Condicion cond2;

    public CondicionAnd(Condicion c1, Condicion c2) {
        super();
        this.cond1 = c1;
        this.cond2 = c2;
    }

    public boolean cumple(ElementoImpresion el) {
        return this.cond1.cumple(el) && this.cond2.cumple(el);
    }
}
