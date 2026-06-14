package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitária responsável por gerenciar a conexão com o banco de dados MySQL.
 * Utiliza o padrão Singleton para garantir uma única instância de conexão.
 */
public class Conexao {

    // ======================================================
    // CONFIGURAÇÕES DO BANCO DE DADOS — altere aqui se necessário
    // ======================================================
    private static final String URL      = "jdbc:mysql://localhost:3306/agenda_telefonica";
    private static final String USUARIO  = "root";
    private static final String SENHA    = "senha333221"; // Coloque sua senha aqui
    // ======================================================

    private static Connection conexao = null;

    // Construtor privado — impede instanciação externa
    private Conexao() {}

    /**
     * Retorna a conexão ativa com o banco de dados.
     * Cria uma nova conexão caso ainda não exista ou esteja fechada.
     */
    public static Connection getConexao() throws SQLException {
        try {
            if (conexao == null || conexao.isClosed()) {
                // Carrega o driver JDBC do MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
                System.out.println("[Conexao] Conexão com o banco estabelecida com sucesso.");
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "Driver MySQL não encontrado. Adicione o mysql-connector-j ao classpath.\n" + e.getMessage()
            );
        }
        return conexao;
    }

    /**
     * Fecha a conexão com o banco de dados caso esteja aberta.
     */
    public static void fecharConexao() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
                System.out.println("[Conexao] Conexão encerrada.");
            }
        } catch (SQLException e) {
            System.err.println("[Conexao] Erro ao fechar conexão: " + e.getMessage());
        }
    }
}
