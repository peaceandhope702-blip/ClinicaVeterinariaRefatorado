package repository;
import java.sql.SQLException;
import java.util.List;
import modelo.*;
public interface TutorRepository {
void inserir(Tutor t) throws SQLException;
Tutor buscarPorNome(String nome) throws SQLException;
List<Tutor> buscar(String termo) throws SQLException;
int contar() throws SQLException;
}