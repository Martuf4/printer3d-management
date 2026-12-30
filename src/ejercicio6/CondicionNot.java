package ejercicio6;

public class CondicionNot extends Condicion {
    private Condicion cond1;
    

    public CondicionNot(Condicion c1) {
        super();
        this.cond1 = c1;
        
    }

    public boolean cumple(ElementoImpresion el) {
        return !this.cond1.cumple(el);
    }
}
