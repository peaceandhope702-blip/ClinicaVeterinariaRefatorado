package repository;
import java.sql.SQLException;
import java.util.List;
import modelo.*;
public interface ConsultaRepository {
void inserir(Consulta x)throws SQLException;
Consulta buscarMaisRecentePorAnimal(String nome)throws SQLException;
void atualizarAtendimento(int id,String tratamento,String observacoes)throws SQLException;
int contar()throws SQLException;
}