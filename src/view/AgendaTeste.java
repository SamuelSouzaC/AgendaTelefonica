package view;

import model.Contato;
import service.AgendaTelefonica;
import util.Conexao;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Classe principal da aplicação — ponto de entrada (método main).
 * Apresenta um menu interativo no console para o usuário
 * realizar as operações de CRUD na Agenda Telefônica.
 *
 * Menu:
 *   1. Adicionar contato   (Create)
 *   2. Remover contato     (Delete)
 *   3. Buscar contato      (Read)
 *   4. Listar contatos     (Read)
 *   5. Atualizar contato   (Update)
 *   6. Sair
 */
public class AgendaTeste {

    private static final AgendaTelefonica agenda = new AgendaTelefonica();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        exibirBoasVindas();

        int opcao = -1;
        do {
            exibirMenu();
            opcao = lerInteiro("  Escolha uma opção: ");

            switch (opcao) {
                case 1 -> adicionarContato();
                case 2 -> removerContato();
                case 3 -> buscarContato();
                case 4 -> listarContatos();
                case 5 -> atualizarContato();
                case 6 -> sair();
                default -> erro("Opção inválida! Digite um número de 1 a 6.");
            }

        } while (opcao != 6);
    }

    // =========================================================================
    // MENU E NAVEGAÇÃO
    // =========================================================================

    private static void exibirBoasVindas() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║       AGENDA TELEFÔNICA  CRUD       ║");
        System.out.println("║     Projeto de Banco de Dados        ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    private static void exibirMenu() {
        System.out.println("\n┌──────────────────────────────────────┐");
        System.out.println("│               MENU PRINCIPAL          │");
        System.out.println("├──────────────────────────────────────┤");
        System.out.println("│  1. Adicionar contato   [CREATE]      │");
        System.out.println("│  2. Remover contato     [DELETE]      │");
        System.out.println("│  3. Buscar contato      [READ]        │");
        System.out.println("│  4. Listar contatos     [READ ALL]    │");
        System.out.println("│  5. Atualizar contato   [UPDATE]      │");
        System.out.println("│  6. Sair                              │");
        System.out.println("└──────────────────────────────────────┘");
    }

    // =========================================================================
    // 1 — CREATE: Adicionar contato
    // =========================================================================

    private static void adicionarContato() {
        titulo("ADICIONAR CONTATO");

        String nome     = lerTexto("  Nome     : ");
        String telefone = lerTexto("  Telefone : ");
        String email    = lerTexto("  E-mail   : ");

        try {
            Contato contato = new Contato(nome, telefone, email);
            agenda.adicionarContato(contato);
            sucesso("Contato \"" + nome + "\" adicionado com sucesso! (ID: " + contato.getId() + ")");
        } catch (IllegalArgumentException e) {
            erro("Dados inválidos: " + e.getMessage());
        } catch (SQLException e) {
            erro("Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    // =========================================================================
    // 2 — DELETE: Remover contato
    // =========================================================================

    private static void removerContato() {
        titulo("REMOVER CONTATO");

        String nome = lerTexto("  Nome do contato a remover: ");

        try {
            agenda.removerContato(nome);
            sucesso("Contato \"" + nome + "\" removido com sucesso!");
        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        } catch (SQLException e) {
            erro("Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    // =========================================================================
    // 3 — READ: Buscar contato pelo nome
    // =========================================================================

    private static void buscarContato() {
        titulo("BUSCAR CONTATO");

        String nome = lerTexto("  Nome (ou trecho) para buscar: ");

        try {
            List<Contato> resultado = agenda.buscarContato(nome);
            System.out.println("\n  " + resultado.size() + " contato(s) encontrado(s):\n");
            resultado.forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        } catch (SQLException e) {
            erro("Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    // =========================================================================
    // 4 — READ ALL: Listar todos os contatos
    // =========================================================================

    private static void listarContatos() {
        titulo("LISTA DE CONTATOS");

        try {
            List<Contato> contatos = agenda.listarContatos();

            if (contatos.isEmpty()) {
                System.out.println("  A agenda está vazia.");
                return;
            }

            System.out.println("  Total de contatos: " + contatos.size() + "\n");
            contatos.forEach(System.out::println);

        } catch (SQLException e) {
            erro("Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    // =========================================================================
    // 5 — UPDATE: Atualizar contato
    // =========================================================================

    private static void atualizarContato() {
        titulo("ATUALIZAR CONTATO");

        // Primeiro busca o contato existente
        String nomeBusca = lerTexto("  Nome do contato a atualizar: ");

        try {
            List<Contato> encontrados = agenda.buscarContato(nomeBusca);

            // Se encontrou mais de um, pede o ID específico
            if (encontrados.size() > 1) {
                System.out.println("\n  Mais de um contato encontrado:");
                encontrados.forEach(System.out::println);
            } else {
                System.out.println("\n  Contato encontrado:");
                System.out.println(encontrados.get(0));
            }

            int id = lerInteiro("\n  Informe o ID do contato a atualizar: ");

            System.out.println("  Deixe em branco para manter o valor atual.");
            String novoNome     = lerTextoOpcional("  Novo Nome     [" + encontrados.get(0).getNome()     + "]: ", encontrados.get(0).getNome());
            String novoTelefone = lerTextoOpcional("  Novo Telefone [" + encontrados.get(0).getTelefone() + "]: ", encontrados.get(0).getTelefone());
            String novoEmail    = lerTextoOpcional("  Novo E-mail   [" + encontrados.get(0).getEmail()    + "]: ", encontrados.get(0).getEmail());

            Contato atualizado = new Contato(id, novoNome, novoTelefone, novoEmail);
            agenda.atualizarContato(atualizado);
            sucesso("Contato atualizado com sucesso!");

        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        } catch (SQLException e) {
            erro("Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    // =========================================================================
    // 6 — SAIR
    // =========================================================================

    private static void sair() {
        System.out.println("\n  Encerrando a Agenda Telefônica...");
        Conexao.fecharConexao();
        scanner.close();
        System.out.println("  Até logo!\n");
        System.exit(0);
    }

    // =========================================================================
    // UTILITÁRIOS DE CONSOLE
    // =========================================================================

    private static void titulo(String texto) {
        System.out.println("\n══════════ " + texto + " ══════════");
    }

    private static void sucesso(String msg) {
        System.out.println("\n  ✔ " + msg);
    }

    private static void erro(String msg) {
        System.out.println("\n  ✘ ERRO: " + msg);
    }

    private static String lerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static String lerTextoOpcional(String prompt, String valorAtual) {
        System.out.print(prompt);
        String entrada = scanner.nextLine().trim();
        return entrada.isEmpty() ? valorAtual : entrada;
    }

    private static int lerInteiro(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                erro("Valor inválido. Digite apenas números inteiros.");
            }
        }
    }
}
