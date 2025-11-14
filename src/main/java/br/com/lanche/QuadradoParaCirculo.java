package br.com.lanche;

public class QuadradoParaCirculo implements FormaGeometrica {
    private final Quadrado quadrado;

    public QuadradoParaCirculo(Quadrado quadrado) {
        this.quadrado = quadrado;
    }

    public double calcularArea() {
        double lado = quadrado.getLado();
        double raio = lado / 2.0;

        return Math.PI * raio * raio;
    }
}
