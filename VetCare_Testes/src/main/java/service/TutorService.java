package service;
import modelo.*;
import repository.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;
import static service.Validacao.*;
public class TutorService {
 private final TutorRepository tutores;
 public TutorService(TutorRepository tutores){this.tutores=tutores;}
 public void cadastrarTutor(String nome,String cpf,String telefone,String endereco)throws SQLException{tutores.inserir(new Tutor(0,texto(nome),texto(cpf),telefone,endereco));}
}
