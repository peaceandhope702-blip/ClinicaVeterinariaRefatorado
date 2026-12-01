package service;
import modelo.*;
import repository.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;
import static service.Validacao.*;
public class DashboardService {
 private final AnimalRepository animais;
 private final ConsultaRepository consultas;
 private final PagamentoRepository pagamentos;
 public DashboardService(AnimalRepository animais,ConsultaRepository consultas,PagamentoRepository pagamentos){this.animais=animais;this.consultas=consultas;this.pagamentos=pagamentos;}
 public int[] resumo()throws SQLException{return new int[]{animais.contar(),consultas.contar(),pagamentos.contarPendentes()};}
}
