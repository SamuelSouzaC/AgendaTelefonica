package model;

/**
 * Classe que representa um Contato na Agenda Telefônica.
 * Contém os atributos básicos: nome, telefone e email.
 */
public class Contato {

    private int id;
    private String nome;
    private String telefone;
    private String email;

    // Construtor sem ID (usado ao inserir novo contato)
    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // Construtor com ID (usado ao recuperar do banco)
    public Contato(int id, String nome, String telefone, String email) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format(
            "┌─────────────────────────────────┐%n" +
            "  ID      : %d%n" +
            "  Nome    : %s%n" +
            "  Telefone: %s%n" +
            "  Email   : %s%n" +
            "└─────────────────────────────────┘",
            id, nome, telefone, email
        );
    }
}
