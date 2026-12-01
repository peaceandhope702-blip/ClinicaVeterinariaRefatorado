package service;
import modelo.*;
import repository.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;
import static service.Validacao.*;
public class PagamentoService {
 private final PagamentoRepository pagamentos;
 private final ConsultaRepository consultas;
 public PagamentoService(PagamentoRepository pagamentos,ConsultaRepository consultas){this.pagamentos=pagamentos;this.consultas=consultas;}
 public void pagar(String animal,BigDecimal valor,boolean pago)throws SQLException{if(valor==null||valor.signum()<=0||valor.stripTrailingZeros().scale()>2)throw new IllegalArgumentException("Valor inválido");pagamentos.inserir(new Pagamento(0,existe(consultas.buscarMaisRecentePorAnimal(texto(animal))),valor,pago));}
}
