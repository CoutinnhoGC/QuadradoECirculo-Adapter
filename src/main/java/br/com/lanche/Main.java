package br.com.lanche;

public class Main {
    public static void main(String[] args) {

        Quadrado quadrado = new Quadrado(5);

        FormaGeometrica circuloAdaptado = new QuadradoParaCirculo(quadrado);

        System.out.println("Área calculada via Adapter: " + circuloAdaptado.calcularArea());
    }
}
