package repository;
import java.sql.SQLException;
import java.util.List;
import modelo.*;
public interface UsuarioRepository {
Usuario autenticar(String login,String senha)throws SQLException;
}