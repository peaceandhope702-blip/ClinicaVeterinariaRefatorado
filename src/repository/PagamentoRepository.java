package repository;
import java.sql.SQLException;
import java.util.List;
import modelo.*;
public interface PagamentoRepository {
void inserir(Pagamento x)throws SQLException;
int contarPendentes()throws SQLException;
}