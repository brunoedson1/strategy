package org.example;

public class CalculoSoma implements EstrategiaCalculo {
    @Override
    public double calcular(double[] valores) {
        double soma = 0;
        for (double v : valores) soma += v;
        return soma;
    }
}