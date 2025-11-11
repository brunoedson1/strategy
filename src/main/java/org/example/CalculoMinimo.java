package org.example;

public class CalculoMinimo implements EstrategiaCalculo {
    @Override
    public double calcular(double[] valores) {
        if (valores.length == 0) return Double.NaN;
        double min = valores[0];
        for (double v : valores) if (v < min) min = v;
        return min;
    }
}