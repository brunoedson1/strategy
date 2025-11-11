package org.example;

public class CalculoMedia implements EstrategiaCalculo {
    @Override
    public double calcular(double[] valores) {
        if (valores.length == 0) return 0;
        double soma = 0;
        for (double v : valores) soma += v;
        return soma / valores.length;
    }
}