package modelo;

public class Veterinario extends Usuario {
    private String crmv;
    private int veterinarioId;

    public Veterinario(int veterinarioId, int id, String nome, String login, String senha, String crmv) {
        super(id, nome, login, senha, "Veterinário");
        this.crmv = crmv; this.veterinarioId = veterinarioId;
    }

    public int getVeterinarioId() { return veterinarioId; }
    public String getCrmv() { return crmv; }
}
