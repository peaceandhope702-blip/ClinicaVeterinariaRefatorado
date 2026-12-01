package clinica;
import modelo.*;
import repository.*;
import service.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public class Main {
 static int total;
 static void check(boolean b,String nome){if(!b)throw new AssertionError(nome);System.out.println("OK - "+nome);total++;}
 interface Acao {void executar() throws Exception;}
 static void rejeita(Acao a,String nome)throws Exception{try{a.executar();}catch(IllegalArgumentException e){check(true,nome);return;}throw new AssertionError(nome);}
 public static void main(String[] args)throws Exception{
  List<Tutor> ts=new ArrayList<>(); List<Animal> as=new ArrayList<>(); List<Consulta> cs=new ArrayList<>(); List<Pagamento> ps=new ArrayList<>();
  TutorRepository t=new TutorRepository(){public void inserir(Tutor x){ts.add(x);}public Tutor buscarPorNome(String n){return ts.stream().filter(x->x.getNome().equals(n)).findFirst().orElse(null);}public List<Tutor> buscar(String n){return ts.stream().filter(x->x.getNome().contains(n)).toList();}public int contar(){return ts.size();}};
  AnimalRepository a=new AnimalRepository(){public void inserir(Animal x){as.add(x);}public Animal buscarPorNome(String n){return as.stream().filter(x->x.getNome().equals(n)).findFirst().orElse(null);}public List<Animal> buscar(String n){return as.stream().filter(x->x.getNome().contains(n)).toList();}public int contar(){return as.size();}};
  Veterinario v=new Veterinario(1,3,"Carlos","carlos","teste","CRMV");
  VeterinarioRepository vr=new VeterinarioRepository(){public Veterinario buscarPorNome(String n){return n.equals("Carlos")?v:null;}public Veterinario primeiro(){return v;}};
  ConsultaRepository c=new ConsultaRepository(){public void inserir(Consulta x){cs.add(x);}public Consulta buscarMaisRecentePorAnimal(String n){return cs.stream().filter(x->x.getAnimal().getNome().equals(n)).findFirst().orElse(null);}public void atualizarAtendimento(int id,String tr,String ob){Consulta x=cs.get(0);cs.set(0,new Consulta(id,x.getAnimal(),x.getVeterinario(),x.getDataHora(),tr,ob));}public int contar(){return cs.size();}};
  PagamentoRepository p=new PagamentoRepository(){public void inserir(Pagamento x){ps.add(x);}public int contarPendentes(){return (int)ps.stream().filter(x->!x.isEfetuado()).count();}};
  TutorService tut=new TutorService(t); AnimalService ani=new AnimalService(a,t); ConsultaService con=new ConsultaService(c,a,vr); PagamentoService pag=new PagamentoService(p,c); BuscaService busca=new BuscaService(a,t);
  tut.cadastrarTutor("Maria","123","51","Rua A");check(ts.size()==1,"Cadastro tutor");rejeita(()->tut.cadastrarTutor("","123","",""),"Nome obrigatório");
  ani.cadastrarAnimal("Bob","Cão","SRD",4,"Maria");check(as.get(0).getTutor()==ts.get(0),"Vínculo animal e tutor");rejeita(()->ani.cadastrarAnimal("X","Cão","",-1,"Maria"),"Idade negativa");rejeita(()->ani.cadastrarAnimal("X","Cão","",1,"Ausente"),"Tutor inexistente");
  con.agendar("Bob","Carlos",LocalDateTime.now().plusDays(1),"Rotina");check(cs.size()==1,"Agendamento");rejeita(()->con.agendar("Bob","Ausente",LocalDateTime.now(),""),"Veterinário inexistente");con.atender("Bob","Tratamento","Retorno");check(cs.get(0).getTratamento().equals("Tratamento"),"Atendimento");
  pag.pagar("Bob",new BigDecimal("150.00"),false);check(ps.size()==1&&!ps.get(0).isEfetuado(),"Pagamento pendente");rejeita(()->pag.pagar("Bob",BigDecimal.ZERO,true),"Valor inválido");check(busca.buscarAnimais("Bob").size()==1&&busca.buscarTutores("Maria").size()==1,"Busca");
  AutenticacaoService auth=new AutenticacaoService((l,s)->l.equals("carlos")&&s.equals("teste")?v:null);check(auth.autenticar("carlos","teste")==v,"Autenticação");rejeita(()->auth.autenticar("carlos","errada"),"Credenciais inválidas");check(Arrays.equals(new DashboardService(a,c,p).resumo(),new int[]{1,1,1}),"Resumo");System.out.println("TOTAL: "+total+" testes aprovados");
 }
}
