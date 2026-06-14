package dao;

import model.Contato;
import util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe DAO (Data Access Object) responsável pelas operações
 * de banco de dados relacionadas à entidade Contato.
 *
 * Implementa o CRUD completo:
 *   C - Create  → inserir()
 *   R - Read    → buscarPorNome(), listarTodos()
 *   U - Update  → atualizar()
 *   D - Delete  → deletar()
 */
public class ContatoDAO {

    // -------------------------------------------------------------------------
    // CREATE
    // -------------------------------------------------------------------------

    /**
     * Insere um novo contato no banco de dados.
     *
     * @param contato Objeto Contato a ser persistido.
     * @throws SQLException em caso de erro no banco.
     */
    public void inserir(Contato contato) throws SQLException {
        String sql = "INSERT INTO contatos (nome, telefone, email) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getTelefone());
            stmt.setString(3, contato.getEmail());
            stmt.executeUpdate();

            // Recupera o ID gerado automaticamente pelo banco
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    contato.setId(rs.getInt(1));
                }
            }
        }
    }

    // -------------------------------------------------------------------------
    // READ — buscar por nome
    // -------------------------------------------------------------------------

    /**
     * Busca contatos cujo nome contenha o trecho informado (busca parcial).
     *
     * @param nome Trecho do nome a ser pesquisado.
     * @return Lista de contatos encontrados.
     * @throws SQLException em caso de erro no banco.
     */
    public List<Contato> buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM contatos WHERE nome LIKE ? ORDER BY nome";
        List<Contato> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nome + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearResultado(rs));
                }
            }
        }
        return lista;
    }

    // -------------------------------------------------------------------------
    // READ — listar todos
    // -------------------------------------------------------------------------

    /**
     * Retorna todos os contatos cadastrados, ordenados pelo nome.
     *
     * @return Lista com todos os contatos.
     * @throws SQLException em caso de erro no banco.
     */
    public List<Contato> listarTodos() throws SQLException {
        String sql = "SELECT * FROM contatos ORDER BY nome";
        List<Contato> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearResultado(rs));
            }
        }
        return lista;
    }

    // -------------------------------------------------------------------------
    // UPDATE
    // -------------------------------------------------------------------------

    /**
     * Atualiza os dados de um contato existente, identificado pelo ID.
     *
     * @param contato Objeto Contato com os novos dados (deve ter o ID preenchido).
     * @throws SQLException em caso de erro no banco.
     */
    public void atualizar(Contato contato) throws SQLException {
        String sql = "UPDATE contatos SET nome = ?, telefone = ?, email = ? WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getTelefone());
            stmt.setString(3, contato.getEmail());
            stmt.setInt(4, contato.getId());
            stmt.executeUpdate();
        }
    }

    // -------------------------------------------------------------------------
    // DELETE
    // -------------------------------------------------------------------------

    /**
     * Remove um contato do banco de dados pelo nome (busca exata, sem case).
     *
     * @param nome Nome exato do contato a ser removido.
     * @return true se ao menos um registro foi deletado, false caso contrário.
     * @throws SQLException em caso de erro no banco.
     */
    public boolean deletar(String nome) throws SQLException {
        String sql = "DELETE FROM contatos WHERE nome = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        }
    }

    // -------------------------------------------------------------------------
    // AUXILIAR — mapeia ResultSet → Contato
    // -------------------------------------------------------------------------

    private Contato mapearResultado(ResultSet rs) throws SQLException {
        return new Contato(
            rs.getInt("id"),
            rs.getString("nome"),
            rs.getString("telefone"),
            rs.getString("email")
        );
    }
}
