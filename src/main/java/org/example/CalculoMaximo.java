package org.example;

public class CalculoMaximo implements EstrategiaCalculo {
    @Override
    public double calcular(double[] valores) {
        if (valores.length == 0) return Double.NaN;
        double max = valores[0];
        for (double v : valores) if (v > max) max = v;
        return max;
    }
}