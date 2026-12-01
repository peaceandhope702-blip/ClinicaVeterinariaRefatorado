package repository;
import java.sql.SQLException;
import java.util.List;
import modelo.*;
public interface AnimalRepository {
void inserir(Animal a)throws SQLException;
Animal buscarPorNome(String nome)throws SQLException;
List<Animal> buscar(String termo)throws SQLException;
int contar()throws SQLException;
}