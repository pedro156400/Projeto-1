package app;

import java.util.Scanner;
import java.util.List;

import modelo.Membro;
import modelo.Paroquia;
import modelo.Pastoral;

import persistencia.MembroDao;
import persistencia.ParoquiaDao;
import persistencia.PastoralDao;
import persistencia.Arquivos;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao = -1;

        do {
            System.out.println("\n===== SISTEMA PAROQUIAL =====");
            System.out.println("1 - Gerenciar pastorais");
            System.out.println("2 - Gerenciar paróquias");
            System.out.println("3 - Gerenciar membros");
            System.out.println("4 - Resetar");
            System.out.println("0 - Sair");

            try {
                opcao = lerInt("Escolha uma opção: ");

                switch (opcao) {
                    case 1:
                        menuPastoral();
                        break;

                    case 2:
                        menuParoquia();
                        break;

                    case 3:
                        menuMembro();
                        break;
                    case 4:
                        String confirmar = lerString(
                                "Deseja apagar todos os cadastros? (S/N): ");

                        if (confirmar.trim().equalsIgnoreCase("S")) {
                            Arquivos.resetarInicializarAgenda();
                        } else {
                            System.out.println("Operação cancelada!");
                        }

                        break;
                    case 0:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        scanner.close();
    }

    // MENU CRUD

    public static int menuCrudMembro() {
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Excluir");
        System.out.println("5 - Buscar por Id");
        System.out.println("6 - Buscar por nome");
        System.out.println("0 - Voltar");

        return lerInt("Escolha uma opção: ");
    }

    public static int menuCrudPastoral() {
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Excluir");
        System.out.println("5 - Buscar por Id");
        System.out.println("6 - Buscar por nome");
        System.out.println("0 - Voltar");

        return lerInt("Escolha uma opção: ");
    }

    public static int menuCrudParoquia() {
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Excluir");
        System.out.println("5 - Buscar por Id");
        System.out.println("6 - Buscar por cidade");
        System.out.println("0 - Voltar");

        return lerInt("Escolha uma opção: ");
    }

    // ==============================
    // PASTORAL
    // ==============================

    public static void menuPastoral() {

        System.out.println("\n===== PASTORAIS =====");

        switch (menuCrudPastoral()) {
            case 1:
                cadastrarPastoral();
                break;

            case 2:
                listarPastorais();
                break;

            case 3:
                atualizarPastoral();
                break;

            case 4:
                excluirPastoral();
                break;
            case 5:
                buscarPastoralPorId();
                break;

            case 6:
                buscarPastoralPorNome();
                break;

            case 0:
                break;

            default:
                System.out.println("Opção inválida!");
        }
    }

    private static void buscarPastoralPorId() {
        int id = lerInt("Digite o ID da Pastoral: ");

        Pastoral p = PastoralDao.buscarId(id);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Pastoral não encontrada!");
        }
    }

    private static void buscarPastoralPorNome() {
        String nome = lerString("Digite o nome da pastoral: ");

        Pastoral p = PastoralDao.buscarNome(nome);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Pastoral não encontrada!");
        }
    }

    public static void cadastrarPastoral() {
        Pastoral p = new Pastoral();

        p.setId(gerarIdPastoral());

        preencherPastoral(p);

        resultado(PastoralDao.salvar(p));
    }

    public static void listarPastorais() {

        for (Pastoral p : PastoralDao.listar()) {
            System.out.println(p);
        }
    }

    public static void atualizarPastoral() {

        listarPastorais();

        int id = lerInt("ID da pastoral: ");

        Pastoral p = PastoralDao.buscarId(id);

        if (p == null) {
            throw new IllegalArgumentException("Pastoral não encontrada!");
        }

        preencherPastoral(p);

        if (!PastoralDao.atualizar(p)) {
            resultado(false);
            return;
        }

        boolean sucesso = true;

        for (Membro m : MembroDao.listar()) {
            if (m.getPastoral() != null &&
                    m.getPastoral().getId() == p.getId()) {

                m.setPastoral(p);

                if (!MembroDao.atualizar(m)) {
                    sucesso = false;
                }
            }
        }

        resultado(sucesso);
    }

    public static void excluirPastoral() {

        listarPastorais();

        int id = lerInt("ID da pastoral: ");

        Pastoral p = PastoralDao.buscarId(id);

        if (p == null) {
            throw new IllegalArgumentException("Pastoral não encontrada!");
        }

        // Impede excluir uma pastoral que possui membros.

        for (Membro m : MembroDao.listar()) {
            if (m.getPastoral() != null &&
                    m.getPastoral().getId() == id) {

                throw new IllegalArgumentException(
                        "Esta pastoral possui membros cadastrados!");
            }
        }

        resultado(PastoralDao.excluir(p));
    }

    public static int gerarIdPastoral() {
        int maiorId = 0;

        for (Pastoral p : PastoralDao.listar()) {
            if (p.getId() > maiorId) {
                maiorId = p.getId();
            }
        }

        return maiorId + 1;
    }

    public static void preencherPastoral(Pastoral p) {

        p.setNome(lerString("Nome da pastoral: "));
        p.setDescricao(lerString("Descrição: "));
    }

    // ==============================
    // PAROQUIA
    // ==============================

    public static void menuParoquia() {

        System.out.println("\n===== PARÓQUIAS =====");

        switch (menuCrudParoquia()) {
            case 1:
                cadastrarParoquia();
                break;

            case 2:
                listarParoquias();
                break;

            case 3:
                atualizarParoquia();
                break;

            case 4:
                excluirParoquia();
                break;
            case 5:
                buscarParoquiaPorId();
                break;
            case 6:
                buscarParoquiaPorCidade();
                break;
            case 0:
                break;

            default:
                System.out.println("Opção inválida!");
        }
    }

    public static void cadastrarParoquia() {
        Paroquia p = new Paroquia();

        p.setId(gerarIdParoquia());

        preencherParoquia(p);

        resultado(ParoquiaDao.salvar(p));
    }

    public static void buscarParoquiaPorId() {
        int id = lerInt("Digite o ID da paróquia: ");

        Paroquia p = ParoquiaDao.buscarId(id);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Paróquia não encontrada!");
        }
    }

    public static void buscarParoquiaPorCidade() {

        String cidade = lerString("Digite o nome da cidade: ");

        List<Paroquia> paroquias = ParoquiaDao.buscarCidade(cidade);

        if (paroquias.isEmpty()) {
            System.out.println("Nenhuma paróquia encontrada!");
        } else {
            for (Paroquia p : paroquias) {
                System.out.println("ID: " + p.getId() + " | " + p);
            }
        }
    }

    public static void listarParoquias() {

        for (Paroquia p : ParoquiaDao.listar()) {

            System.out.println("ID: " + p.getId() + " | " + p);
        }
    }

    public static void atualizarParoquia() {

        listarParoquias();

        int id = lerInt("ID da paróquia: ");

        Paroquia p = ParoquiaDao.buscarId(id);

        if (p == null) {
            throw new IllegalArgumentException("Paróquia não encontrada!");
        }

        preencherParoquia(p);

        resultado(ParoquiaDao.atualizar(p));
    }

    public static void excluirParoquia() {

        listarParoquias();

        int id = lerInt("ID da paróquia: ");

        Paroquia p = ParoquiaDao.buscarId(id);

        if (p == null) {
            throw new IllegalArgumentException("Paróquia não encontrada!");
        }

        resultado(ParoquiaDao.excluir(p));
    }

    public static int gerarIdParoquia() {
        int maiorId = 0;

        for (Paroquia p : ParoquiaDao.listar()) {
            if (p.getId() > maiorId) {
                maiorId = p.getId();
            }
        }

        return maiorId + 1;
    }

    public static void preencherParoquia(Paroquia p) {

        p.setNome(lerString("Nome da paróquia: "));
        p.setCidade(lerString("Cidade: "));
        p.setTelefone(lerString("Telefone (apenas números): "));
        p.setSacerdote(lerString("Nome do sacerdote: "));
    }

    // ==============================
    // MEMBRO
    // ==============================

    public static void menuMembro() {

        System.out.println("\n===== MEMBROS =====");

        switch (menuCrudMembro()) {
            case 1:
                cadastrarMembro();
                break;

            case 2:
                listarMembros();
                break;

            case 3:
                atualizarMembro();
                break;

            case 4:
                excluirMembro();
                break;

            case 5:
                buscarMembroPorId();
                break;
            case 6:
                buscarMembroPorNome();
                break;

            case 0:
                break;

            default:
                System.out.println("Opção inválida!");
        }
    }

    public static void cadastrarMembro() {
        Membro m = new Membro();

        m.setId(gerarIdMembro());

        preencherMembro(m);

        resultado(MembroDao.salvar(m));
    }

    public static void listarMembros() {

        for (Membro m : MembroDao.listar()) {

            System.out.println(m);
        }
    }

    public static void buscarMembroPorNome() {
        String nome = lerString("Digite o nome do membro: ");

        Membro m = MembroDao.buscarNome(nome);

        if (m != null) {
            System.out.println(m);
        } else {
            System.out.println("Membro não encontrado!");
        }
    }

    public static void atualizarMembro() {

        listarMembros();

        int id = lerInt("ID do membro: ");

        Membro m = MembroDao.buscarId(id);

        if (m == null) {
            throw new IllegalArgumentException("Membro não encontrado!");
        }

        preencherMembro(m);

        resultado(MembroDao.atualizar(m));
    }

    public static void excluirMembro() {

        listarMembros();

        int id = lerInt("ID do membro: ");

        Membro m = MembroDao.buscarId(id);

        if (m == null) {
            throw new IllegalArgumentException("Membro não encontrado!");
        }

        resultado(MembroDao.excluir(m));
    }

    public static void buscarMembroPorId() {
        int id = lerInt("ID do membro: ");
        Membro m = MembroDao.buscarId(id);
        if (m != null) {
            System.out.println(m);
        } else {
            System.out.println("Membro não encontrado!");
        }
    }

    public static void preencherMembro(Membro m) {

        m.setNome(lerString("Nome: "));
        m.setTelefone(lerString("Telefone (apenas números): "));
        m.setEmail(lerString("Email: "));

        // Escolha da pastoral

        System.out.println("\nPastorais disponíveis:");

        listarPastorais();

        int idPastoral = lerInt("Digite o ID da pastoral: ");

        Pastoral p = PastoralDao.buscarId(idPastoral);

        if (p == null) {
            throw new IllegalArgumentException("Pastoral inexistente!");
        }

        m.setPastoral(p);

        // Escolha da função

        System.out.println("\n1 - Coordenador");
        System.out.println("2 - Vice-coordenador");
        System.out.println("3 - Membro");

        int funcao = lerInt("Escolha a função: ");

        switch (funcao) {

            case 1:
                m.setFuncao("Coordenador");
                break;

            case 2:
                m.setFuncao("Vice-coordenador");
                break;

            case 3:
                m.setFuncao("Membro");
                break;

            default:
                throw new IllegalArgumentException("Função inválida!");
        }

        validarCoordenacao(m);
    }

    // Impede coordenadores e vice-coordenadores duplicados

    public static void validarCoordenacao(Membro m) {

        if ("Membro".equals(m.getFuncao())) {
            return;
        }

        for (Membro cadastrado : MembroDao.listar()) {

            if (cadastrado.getId() != m.getId() &&
                    cadastrado.getPastoral() != null &&
                    cadastrado.getPastoral().getId() == m.getPastoral().getId() &&
                    m.getFuncao().equals(cadastrado.getFuncao())) {

                throw new IllegalArgumentException(
                        "Esta pastoral já possui um " + m.getFuncao());
            }
        }
    }

    public static int gerarIdMembro() {
        int maiorId = 0;

        for (Membro m : MembroDao.listar()) {
            if (m.getId() > maiorId) {
                maiorId = m.getId();
            }
        }

        return maiorId + 1;
    }

    // ==============================
    // METODOS AUXILIARES
    // ==============================

    public static String lerString(String mensagem) {

        System.out.print(mensagem);

        return scanner.nextLine();
    }

    public static int lerInt(String mensagem) {

        System.out.print(mensagem);

        return Integer.parseInt(scanner.nextLine().trim());
    }

    public static void resultado(boolean sucesso) {

        if (sucesso) {
            System.out.println("Operação realizada com sucesso!");
        } else {
            System.out.println("Falha ao realizar operação!");
        }
    }
}
