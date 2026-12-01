package repository;
import java.sql.SQLException;
import java.util.List;
import modelo.*;
public interface VeterinarioRepository {
Veterinario buscarPorNome(String nome)throws SQLException;
Veterinario primeiro()throws SQLException;
}