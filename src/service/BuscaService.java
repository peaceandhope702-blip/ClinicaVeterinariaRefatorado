package service;
import modelo.*;
import repository.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;
import static service.Validacao.*;
public class BuscaService {
 private final AnimalRepository animais;
 private final TutorRepository tutores;
 public BuscaService(AnimalRepository animais,TutorRepository tutores){this.animais=animais;this.tutores=tutores;}
 public List<Animal> buscarAnimais(String termo)throws SQLException{return animais.buscar(texto(termo));}
 public List<Tutor> buscarTutores(String termo)throws SQLException{return tutores.buscar(texto(termo));}
}
