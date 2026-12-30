package ejercicio6;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Piezas simples
        Pieza soporte = new Pieza("Soporte", "Soporte para celular", 20, "Negro", 120);
        Pieza base = new Pieza("Base", "Base rectangular", 30, "Blanco", 180);
        Pieza tapa = new Pieza("Tapa", "Tapa protectora", 15, "Rojo", 90);

        // Pieza compuesta
        PiezaCompuesta estructura = new PiezaCompuesta(
            "Estructura", "Estructura completa", 2, 30
        );

        estructura.agregarPiezas(soporte);
        estructura.agregarPiezas(base);

        // Otra pieza compuesta
        PiezaCompuesta producto = new PiezaCompuesta(
            "Producto", "Producto terminado", 1, 20
        );

        producto.agregarPiezas(estructura);
        producto.agregarPiezas(tapa);

        // Pieza exclusiva
        PiezaExclusiva exclusiva = new PiezaExclusiva(
            "Edicion especial", "Pieza exclusiva", 10, "Azul", 60, 500
        );

        // Pieza condicionada: solamente acepta piezas de color negro
        PiezaCondicionada negras = new PiezaCondicionada(
            "Piezas negras", "Compuesta de piezas negras", 0, 0,
            new CondicionPorColor("Negro")
        );

        negras.agregarPiezas(soporte);
        negras.agregarPiezas(base);
        negras.agregarPiezas(tapa);

        // Costos
        System.out.println("Costo del soporte: $" + soporte.getCosto());
        System.out.println("Costo de la estructura: $" + estructura.getCosto());
        System.out.println("Costo del producto: $" + producto.getCosto());
        System.out.println("Costo de la pieza exclusiva: $" + exclusiva.getCosto());

        // Cantidad de piezas
        System.out.println("\nCantidad de piezas del producto: " +
            producto.getCantPiezas());

        // Colores
        System.out.println("Colores del producto: " + producto.getColor());

        // Búsqueda por condición
        ArrayList<Pieza> resultado =
            producto.busquedaPorCondicion(new CondicionPorPLA(25));

        System.out.println("\nPiezas que utilizan menos de 25 de PLA:");

        for (Pieza p : resultado) {
            System.out.println(p.getNombre());
        }

        // Piezas aceptadas por la pieza condicionada
        System.out.println("\nCantidad de piezas negras aceptadas: " +
            negras.getCantPiezas());
    }
}
