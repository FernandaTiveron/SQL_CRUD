import java.sql.*;

public class Main {

    // conexão com banco
    private static final String URL = "jdbc:mysql://localhost:3306/crud_java";
    private static final String USER = "root";
    private static final String PASSWORD = "MsqlFRT136621!";

    public static void main(String[] args) {

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            // 1. INSERT
            inserirUsuario(conn, "João Silva", "joao@email.com");

            // 2. UPDATE
            atualizarEmail(conn, "João Silva", "joao.novo@email.com");

            // 3. SELECT
            listarUsuarios(conn);

            // 4. DELETE
            deletarUsuario(conn, "João Silva");

            // 5. SELECT FINAL
            listarUsuarios(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // INSERT
    // =========================
    public static void inserirUsuario(Connection conn, String nome, String email) throws SQLException {
        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, nome);
        stmt.setString(2, email);

        stmt.executeUpdate();

        System.out.println("✔ Usuário inserido com sucesso!");
    }

    // =========================
    // UPDATE
    // =========================
    public static void atualizarEmail(Connection conn, String nome, String novoEmail) throws SQLException {
        String sql = "UPDATE usuarios SET email = ? WHERE nome = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, novoEmail);
        stmt.setString(2, nome);

        int linhas = stmt.executeUpdate();

        System.out.println("✔ Usuários atualizados: " + linhas);
    }

    // =========================
    // DELETE
    // =========================
    public static void deletarUsuario(Connection conn, String nome) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE nome = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, nome);

        int linhas = stmt.executeUpdate();

        System.out.println("✔ Usuários deletados: " + linhas);
    }

    // =========================
    // SELECT
    // =========================
    public static void listarUsuarios(Connection conn) throws SQLException {
        String sql = "SELECT * FROM usuarios";

        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        System.out.println("\n--- LISTA DE USUÁRIOS ---");

        while (rs.next()) {
            System.out.println(
                    "ID: " + rs.getInt("id") +
                            " - Nome: " + rs.getString("nome") +
                            " - Email: " + rs.getString("email")
            );
        }
    }
}