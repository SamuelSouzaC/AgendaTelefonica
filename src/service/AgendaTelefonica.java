package service;

import dao.ContatoDAO;
import model.Contato;

import java.sql.SQLException;
import java.util.List;

/**
 * Classe de serviço que gerencia os contatos da Agenda Telefônica.
 * Atua como intermediária entre a camada de visão (AgendaTeste) e o DAO.
 *
 * Métodos disponíveis:
 *   adicionarContato  → Create
 *   buscarContato     → Read
 *   listarContatos    → Read (todos)
 *   atualizarContato  → Update
 *   removerContato    → Delete
 */
public class AgendaTelefonica {

    private final ContatoDAO dao;

    public AgendaTelefonica() {
        this.dao = new ContatoDAO();
    }

    // -------------------------------------------------------------------------
    // CREATE — Adicionar contato
    // -------------------------------------------------------------------------

    /**
     * Adiciona um novo contato à agenda após validar os dados.
     *
     * @param contato Objeto Contato a ser salvo.
     * @throws IllegalArgumentException se algum campo obrigatório estiver vazio.
     * @throws SQLException             se ocorrer erro no banco de dados.
     */
    public void adicionarContato(Contato contato) throws SQLException {
        validarContato(contato);

        // Verifica duplicidade de nome
        List<Contato> existentes = dao.buscarPorNome(contato.getNome());
        for (Contato c : existentes) {
            if (c.getNome().equalsIgnoreCase(contato.getNome())) {
                throw new IllegalArgumentException(
                    "Já existe um contato com o nome \"" + contato.getNome() + "\"."
                );
            }
        }

        dao.inserir(contato);
    }

    // -------------------------------------------------------------------------
    // READ — Buscar por nome
    // -------------------------------------------------------------------------

    /**
     * Busca contatos pelo nome (aceita busca parcial).
     *
     * @param nome Trecho do nome a pesquisar.
     * @return Lista de contatos encontrados.
     * @throws IllegalArgumentException se o nome for vazio.
     * @throws SQLException             se ocorrer erro no banco de dados.
     */
    public List<Contato> buscarContato(String nome) throws SQLException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe um nome para a busca.");
        }

        List<Contato> resultado = dao.buscarPorNome(nome.trim());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException(
                "Nenhum contato encontrado com o nome \"" + nome + "\"."
            );
        }
        return resultado;
    }

    // -------------------------------------------------------------------------
    // READ — Listar todos
    // -------------------------------------------------------------------------

    /**
     * Retorna todos os contatos cadastrados na agenda.
     *
     * @return Lista completa de contatos.
     * @throws SQLException             se ocorrer erro no banco de dados.
     */
    public List<Contato> listarContatos() throws SQLException {
        return dao.listarTodos();
    }

    // -------------------------------------------------------------------------
    // UPDATE — Atualizar contato
    // -------------------------------------------------------------------------

    /**
     * Atualiza os dados de um contato existente.
     *
     * @param contato Objeto Contato com o ID e os novos dados preenchidos.
     * @throws IllegalArgumentException se os dados forem inválidos.
     * @throws SQLException             se ocorrer erro no banco de dados.
     */
    public void atualizarContato(Contato contato) throws SQLException {
        if (contato.getId() <= 0) {
            throw new IllegalArgumentException("ID do contato inválido para atualização.");
        }
        validarContato(contato);
        dao.atualizar(contato);
    }

    // -------------------------------------------------------------------------
    // DELETE — Remover contato
    // -------------------------------------------------------------------------

    /**
     * Remove um contato da agenda pelo nome.
     *
     * @param nome Nome exato do contato a remover.
     * @throws IllegalArgumentException se o contato não for encontrado.
     * @throws SQLException             se ocorrer erro no banco de dados.
     */
    public void removerContato(String nome) throws SQLException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do contato a ser removido.");
        }

        boolean removido = dao.deletar(nome.trim());

        if (!removido) {
            throw new IllegalArgumentException(
                "Contato \"" + nome + "\" não encontrado na agenda."
            );
        }
    }

    // -------------------------------------------------------------------------
    // AUXILIAR — Validação de campos
    // -------------------------------------------------------------------------

    private void validarContato(Contato contato) {
        if (contato == null) {
            throw new IllegalArgumentException("Contato não pode ser nulo.");
        }
        if (contato.getNome() == null || contato.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do contato é obrigatório.");
        }
        if (contato.getTelefone() == null || contato.getTelefone().trim().isEmpty()) {
            throw new IllegalArgumentException("O telefone do contato é obrigatório.");
        }
        if (contato.getEmail() == null || contato.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail do contato é obrigatório.");
        }
        if (!contato.getEmail().contains("@")) {
            throw new IllegalArgumentException("E-mail inválido: deve conter '@'.");
        }
    }
}
