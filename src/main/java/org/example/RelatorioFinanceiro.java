package org.example;

public class RelatorioFinanceiro {
    private EstrategiaCalculo estrategia;

    public RelatorioFinanceiro(EstrategiaCalculo estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaCalculo estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularResumo(double[] valores) {
        return estrategia.calcular(valores);
    }
}