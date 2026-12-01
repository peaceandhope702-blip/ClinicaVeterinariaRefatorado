package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexao {
    private static final String URL = System.getProperty("db.url", "jdbc:mysql://localhost:3306/clinica_veterinaria?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo");
    private static final String USUARIO = System.getProperty("db.user", "root");
    private static final String SENHA = System.getProperty("db.password", "");

    private Conexao() {}

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    public static boolean testar() {
        try (Connection c = conectar()) { return c != null && !c.isClosed(); }
        catch (SQLException e) { return false; }
    }
}
