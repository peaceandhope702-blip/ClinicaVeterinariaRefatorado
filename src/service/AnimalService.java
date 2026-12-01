package service;
import modelo.*;
import repository.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;
import static service.Validacao.*;
public class AnimalService {
 private final AnimalRepository animais;
 private final TutorRepository tutores;
 public AnimalService(AnimalRepository animais,TutorRepository tutores){this.animais=animais;this.tutores=tutores;}
 public void cadastrarAnimal(String nome,String tipo,String raca,int idade,String tutor)throws SQLException{if(idade<0)throw new IllegalArgumentException("Idade inválida");animais.inserir(new Animal(0,texto(nome),texto(tipo),raca,idade,existe(tutores.buscarPorNome(texto(tutor)))));}
}
