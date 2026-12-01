package service;
import modelo.*;
import repository.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;
import static service.Validacao.*;
public class ConsultaService {
 private final ConsultaRepository consultas;
 private final AnimalRepository animais;
 private final VeterinarioRepository veterinarios;
 public ConsultaService(ConsultaRepository consultas,AnimalRepository animais,VeterinarioRepository veterinarios){this.consultas=consultas;this.animais=animais;this.veterinarios=veterinarios;}
 public void agendar(String animal,String vet,LocalDateTime data,String obs)throws SQLException{consultas.inserir(new Consulta(0,existe(animais.buscarPorNome(texto(animal))),existe(veterinarios.buscarPorNome(texto(vet))),existe(data),"",obs));}
 public void atender(String animal,String tratamento,String obs)throws SQLException{consultas.atualizarAtendimento(existe(consultas.buscarMaisRecentePorAnimal(texto(animal))).getId(),tratamento,obs);}
}
