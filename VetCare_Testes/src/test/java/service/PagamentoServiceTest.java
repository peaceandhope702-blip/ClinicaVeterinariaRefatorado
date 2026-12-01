package service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import modelo.Consulta;
import modelo.Pagamento;
import repository.ConsultaRepository;
import repository.PagamentoRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoServiceTest {
    private final List<Pagamento> registros = new ArrayList<>();
    private final Consulta consulta = new Consulta(1, null, null,
            LocalDateTime.of(2026, 12, 1, 10, 0), "", "");
    private final PagamentoRepository pagamentos = new PagamentoRepository() {
        public void inserir(Pagamento p) { registros.add(p); }
        public int contarPendentes() { return (int) registros.stream().filter(p -> !p.isEfetuado()).count(); }
    };
    private final ConsultaRepository consultas = new ConsultaRepository() {
        public void inserir(Consulta c) { throw new UnsupportedOperationException(); }
        public Consulta buscarMaisRecentePorAnimal(String nome) { return "Bob".equals(nome) ? consulta : null; }
        public void atualizarAtendimento(int id, String t, String o) { throw new UnsupportedOperationException(); }
        public int contar() { return 1; }
    };
    private final PagamentoService service = new PagamentoService(pagamentos, consultas);

    @Test void registraPagamentoValido() throws Exception {
        service.pagar("Bob", new BigDecimal("150.00"), true);
        assertEquals(1, registros.size());
        assertEquals(new BigDecimal("150.00"), registros.get(0).getValor());
        assertSame(consulta, registros.get(0).getConsulta());
        assertTrue(registros.get(0).isEfetuado());
    }
    @Test void registraPagamentoPendente() throws Exception {
        service.pagar("Bob", new BigDecimal("80.00"), false);
        assertEquals(1, pagamentos.contarPendentes());
    }
    @Test void rejeitaZero() { rejeita(BigDecimal.ZERO); }
    @Test void rejeitaNegativo() { rejeita(new BigDecimal("-10.00")); }
    @Test void rejeitaNulo() { rejeita(null); }
    @Test void rejeitaTresCasasDecimais() { rejeita(new BigDecimal("10.001")); }
    @Test void rejeitaConsultaInexistente() {
        assertThrows(IllegalArgumentException.class, () -> service.pagar("Ausente", BigDecimal.TEN, true));
        assertTrue(registros.isEmpty());
    }
    private void rejeita(BigDecimal valor) {
        assertThrows(IllegalArgumentException.class, () -> service.pagar("Bob", valor, true));
        assertTrue(registros.isEmpty());
    }
}
