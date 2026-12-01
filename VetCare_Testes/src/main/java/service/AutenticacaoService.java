package service;
import modelo.*;
import repository.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;
import static service.Validacao.*;
public class AutenticacaoService {
 private final UsuarioRepository usuarios;
 public AutenticacaoService(UsuarioRepository usuarios){this.usuarios=usuarios;}
 public Usuario autenticar(String login,String senha)throws SQLException{return existe(usuarios.autenticar(texto(login),senha));}
}
