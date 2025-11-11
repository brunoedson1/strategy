import org.example.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RelatorioFinanceiroTest {

    @Test
    public void testeSoma() {
        RelatorioFinanceiro relatorio = new RelatorioFinanceiro(new CalculoSoma());
        double resultado = relatorio.calcularResumo(new double[]{10, 20, 30});
        assertEquals(60, resultado);
    }

    @Test
    public void testeMedia() {
        RelatorioFinanceiro relatorio = new RelatorioFinanceiro(new CalculoMedia());
        double resultado = relatorio.calcularResumo(new double[]{10, 20, 30});
        assertEquals(20, resultado);
    }

    @Test
    public void testeMaximo() {
        RelatorioFinanceiro relatorio = new RelatorioFinanceiro(new CalculoMaximo());
        double resultado = relatorio.calcularResumo(new double[]{10, 20, 30});
        assertEquals(30, resultado);
    }

    @Test
    public void testeMinimo() {
        RelatorioFinanceiro relatorio = new RelatorioFinanceiro(new CalculoMinimo());
        double resultado = relatorio.calcularResumo(new double[]{10, 20, 30});
        assertEquals(10, resultado);
    }

    @Test
    public void testeTrocaEstrategia() {
        RelatorioFinanceiro relatorio = new RelatorioFinanceiro(new CalculoSoma());
        double[] valores = {10, 20, 30};
        assertEquals(60, relatorio.calcularResumo(valores));
        relatorio.setEstrategia(new CalculoMedia());
        assertEquals(20, relatorio.calcularResumo(valores));
    }
}