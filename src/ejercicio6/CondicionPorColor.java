package ejercicio6;

public class CondicionPorColor extends Condicion {
    private String color;

    public CondicionPorColor(String c) {
        super();
        this.color = c;
    }

    public boolean cumple(ElementoImpresion el) {
        for(String s : el.getColor()) {
            if(s.toUpperCase().equals(this.color.toUpperCase())) {
                return true;
            }
        }
        return false;
    }
}
