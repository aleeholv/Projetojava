import java.util.*;

public class Main {

    // [Kauan] Entrada de dados, log do sistema e persistencia
    private static final Scanner sc = new Scanner(System.in);
    private static final LogSistema log = new LogSistema();
    private static final PersistenciaDados persistencia = new PersistenciaDados();

    // [Kauan] Controle de sessao (qual funcionario esta logado agora)
    private static Funcionario funcionarioLogado = null;

    // [Joao] Repositorios em memoria de Cliente e Funcionario
    private static final List<Cliente> clientes = new ArrayList<>();
    private static final List<Funcionario> funcionarios = new ArrayList<>();

    // [Alessandra] Repositorios em memoria de Filme e Categoria
    private static final List<Filme> filmes = new ArrayList<>();
    private static final List<Categoria> categorias = new ArrayList<>();

    // [Daniel] Repositorios em memoria de Locacao e Pagamento
    private static final List<Locacao> locacoes = new ArrayList<>();
    private static final List<Pagamento> pagamentos = new ArrayList<>();

    public static void main(String[] args) {
        persistencia.carregar();   // [Kauan] carregar dados salvos anteriormente
        seedDadosIniciais();       // dados de exemplo, so para facilitar os testes
        exibirBoasVindas();

        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerInt("Escolha uma opcao: ");
            switch (opcao) {
                case 1 -> menuLogin();
                case 2 -> executarComLogin(Main::menuClientes);
                case 3 -> executarComLogin(Main::menuFuncionarios);
                case 4 -> executarComLogin(Main::menuFilmes);
                case 5 -> executarComLogin(Main::menuCategorias);
                case 6 -> executarComLogin(Main::menuLocacoes);
                case 7 -> executarComLogin(Main::menuPagamentos);
                case 8 -> executarComLogin(Main::menuRelatorios);
                case 0 -> encerrarSistema();
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        sc.close();
    }


    // INFRAESTRUTURA DO MENU (uso comum a todas as pessoas)


    private static void exibirBoasVindas() {
        System.out.println("=====================================================");
        System.out.println("   SISTEMA DE LOCADORA DE FILMES - SEJA BEM-VINDO!");
        System.out.println("   Login de teste -> usuario: admin | senha: admin");
        System.out.println("=====================================================");
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n================= MENU PRINCIPAL =================");
        System.out.println("1 - Login                 [Pessoa 1]");
        System.out.println("2 - Clientes               [Pessoa 1]");
        System.out.println("3 - Funcionarios           [Pessoa 1]");
        System.out.println("4 - Filmes                 [Pessoa 2]");
        System.out.println("5 - Categorias             [Pessoa 2]");
        System.out.println("6 - Locacoes               [Pessoa 3]");
        System.out.println("7 - Pagamentos             [Pessoa 3]");
        System.out.println("8 - Relatorios             [Pessoa 4]");
        System.out.println("0 - Sair");
        System.out.println("====================================================");
    }

    // [Kauan] Controle de sessao: so libera os menus se houver login ativo
    private static void executarComLogin(Runnable acao) {
        if (funcionarioLogado == null) {
            System.out.println("\n>> Faca login primeiro (opcao 1).");
            return;
        }
        acao.run();
    }

    private static int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor valido.");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine().trim();
    }


    // [Joao] LOGIN / LOGOUT - usa a interface Autenticavel (Funcionario)


    private static void menuLogin() {
        if (funcionarioLogado != null) {
            System.out.println("Funcionario " + funcionarioLogado.getNome() + " ja esta logado.");
            if (lerTexto("Deseja fazer logout? (s/n): ").equalsIgnoreCase("s")) {
                funcionarioLogado.realizarLogout();
                log.registrar("Logout realizado: " + funcionarioLogado.getNome());
                System.out.println("Logout realizado com sucesso.");
                funcionarioLogado = null;
            }
            return;
        }

        String usuario = lerTexto("Usuario: ");
        String senha = lerTexto("Senha: ");

        try {
            funcionarioLogado = autenticar(usuario, senha);
            log.registrar("Login realizado: " + funcionarioLogado.getNome());
            System.out.println("Login realizado com sucesso! Bem-vindo(a), " + funcionarioLogado.getNome() + ".");
        } catch (LoginInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static Funcionario autenticar(String usuario, String senha) throws LoginInvalidoException {
        for (Funcionario f : funcionarios) {
            if (f.realizarLogin(usuario, senha)) {
                return f;
            }
        }
        throw new LoginInvalidoException("Usuario ou senha invalidos.");
    }


    // [Joao] CRUD DE CLIENTES

    private static void menuClientes() {
        int opcao;
        do {
            System.out.println("\n--- MENU CLIENTES [Pessoa 1] ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Alterar cliente");
            System.out.println("3 - Excluir cliente");
            System.out.println("4 - Listar clientes");
            System.out.println("5 - Buscar cliente por ID");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> alterarCliente();
                case 3 -> excluirCliente();
                case 4 -> listarClientes();
                case 5 -> buscarClientePorIdMenu();
                case 0 -> { }
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarCliente() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        String telefone = lerTexto("Telefone: ");

        Cliente cliente = new Cliente(nome, cpf, telefone);
        clientes.add(cliente);
        log.registrar("Cliente cadastrado: " + nome);
        System.out.println("Cliente cadastrado com sucesso! " + cliente);
    }

    private static void alterarCliente() {
        try {
            Cliente cliente = buscarClientePorId(lerInt("ID do cliente: "));
            String nome = lerTexto("Novo nome (" + cliente.getNome() + "): ");
            if (!nome.isEmpty()) cliente.setNome(nome);
            String telefone = lerTexto("Novo telefone (" + cliente.getTelefone() + "): ");
            if (!telefone.isEmpty()) cliente.setTelefone(telefone);

            log.registrar("Cliente alterado: " + cliente.getNome());
            System.out.println("Cliente atualizado: " + cliente);
        } catch (ClienteNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void excluirCliente() {
        try {
            Cliente cliente = buscarClientePorId(lerInt("ID do cliente: "));
            clientes.remove(cliente);
            log.registrar("Cliente removido: " + cliente.getNome());
            System.out.println("Cliente removido com sucesso.");
        } catch (ClienteNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        clientes.forEach(System.out::println);
    }

    private static void buscarClientePorIdMenu() {
        try {
            System.out.println(buscarClientePorId(lerInt("ID do cliente: ")));
        } catch (ClienteNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static Cliente buscarClientePorId(int id) throws ClienteNaoEncontradoException {
        for (Cliente c : clientes) {
            if (c.getId() == id) return c;
        }
        throw new ClienteNaoEncontradoException("Cliente com ID " + id + " nao encontrado.");
    }


    // [Joao] CRUD DE FUNCIONARIOS


    private static void menuFuncionarios() {
        int opcao;
        do {
            System.out.println("\n--- MENU FUNCIONARIOS [Pessoa 1] ---");
            System.out.println("1 - Cadastrar funcionario");
            System.out.println("2 - Alterar funcionario");
            System.out.println("3 - Excluir funcionario");
            System.out.println("4 - Listar funcionarios");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> cadastrarFuncionario();
                case 2 -> alterarFuncionario();
                case 3 -> excluirFuncionario();
                case 4 -> listarFuncionarios();
                case 0 -> { }
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarFuncionario() {
        String nome = lerTexto("Nome: ");
        String usuario = lerTexto("Usuario: ");
        String senha = lerTexto("Senha: ");
        String cargo = lerTexto("Cargo: ");

        Funcionario funcionario = new Funcionario(nome, usuario, senha, cargo);
        funcionarios.add(funcionario);
        log.registrar("Funcionario cadastrado: " + nome);
        System.out.println("Funcionario cadastrado com sucesso! " + funcionario);
    }

    private static void alterarFuncionario() {
        Funcionario funcionario = buscarFuncionarioPorId(lerInt("ID do funcionario: "));
        if (funcionario == null) {
            System.out.println("Funcionario nao encontrado.");
            return;
        }
        String cargo = lerTexto("Novo cargo (" + funcionario.getCargo() + "): ");
        if (!cargo.isEmpty()) funcionario.setCargo(cargo);

        log.registrar("Funcionario alterado: " + funcionario.getNome());
        System.out.println("Funcionario atualizado: " + funcionario);
    }

    private static void excluirFuncionario() {
        Funcionario funcionario = buscarFuncionarioPorId(lerInt("ID do funcionario: "));
        if (funcionario == null) {
            System.out.println("Funcionario nao encontrado.");
            return;
        }
        funcionarios.remove(funcionario);
        log.registrar("Funcionario removido: " + funcionario.getNome());
        System.out.println("Funcionario removido com sucesso.");
    }

    private static void listarFuncionarios() {
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastrado.");
            return;
        }
        funcionarios.forEach(System.out::println);
    }

    private static Funcionario buscarFuncionarioPorId(int id) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id) return f;
        }
        return null;
    }


    // [Alessandra] CRUD DE FILMES (com sobrecarga de busca: por nome e por ID)


    private static void menuFilmes() {
        int opcao;
        do {
            System.out.println("\n--- MENU FILMES [Pessoa 2] ---");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Alterar filme");
            System.out.println("3 - Excluir filme");
            System.out.println("4 - Listar filmes");
            System.out.println("5 - Buscar filme por nome");
            System.out.println("6 - Buscar filme por ID");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> cadastrarFilme();
                case 2 -> alterarFilme();
                case 3 -> excluirFilme();
                case 4 -> listarFilmes();
                case 5 -> buscarFilmePorNomeMenu();
                case 6 -> buscarFilmePorIdMenu();
                case 0 -> { }
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarFilme() {
        String titulo = lerTexto("Titulo: ");
        String categoria = lerTexto("Categoria: ");
        int tipo = lerInt("Tipo (1-Fisico / 2-Digital): ");

        // [Alessandra] Polimorfismo: a variavel e do tipo Filme (abstrato), mas o

        Filme filme = (tipo == 2) ? new FilmeDigital(titulo, categoria) : new FilmeFisico(titulo, categoria);
        filmes.add(filme);
        log.registrar("Filme cadastrado: " + titulo);
        System.out.println("Filme cadastrado com sucesso! " + filme);
    }

    private static void alterarFilme() {
        try {
            Filme filme = buscarFilme(lerInt("ID do filme: "));
            String titulo = lerTexto("Novo titulo (" + filme.getTitulo() + "): ");
            if (!titulo.isEmpty()) filme.setTitulo(titulo);
            String categoria = lerTexto("Nova categoria (" + filme.getCategoria() + "): ");
            if (!categoria.isEmpty()) filme.setCategoria(categoria);

            log.registrar("Filme alterado: " + filme.getTitulo());
            System.out.println("Filme atualizado: " + filme);
        } catch (FilmeNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void excluirFilme() {
        try {
            Filme filme = buscarFilme(lerInt("ID do filme: "));
            filmes.remove(filme);
            log.registrar("Filme removido: " + filme.getTitulo());
            System.out.println("Filme removido com sucesso.");
        } catch (FilmeNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarFilmes() {
        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }
        filmes.forEach(System.out::println);
    }

    private static void buscarFilmePorNomeMenu() {
        try {
            System.out.println(buscarFilme(lerTexto("Titulo: ")));
        } catch (FilmeNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void buscarFilmePorIdMenu() {
        try {
            System.out.println(buscarFilme(lerInt("ID: ")));
        } catch (FilmeNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // [Alessandra] Sobrecarga de metodo: mesmo nome, parametros diferentes
    private static Filme buscarFilme(String titulo) throws FilmeNaoEncontradoException {
        for (Filme f : filmes) {
            if (f.getTitulo().equalsIgnoreCase(titulo)) return f;
        }
        throw new FilmeNaoEncontradoException("Filme '" + titulo + "' nao encontrado.");
    }

    private static Filme buscarFilme(int id) throws FilmeNaoEncontradoException {
        for (Filme f : filmes) {
            if (f.getId() == id) return f;
        }
        throw new FilmeNaoEncontradoException("Filme com ID " + id + " nao encontrado.");
    }

    // [Alessandra] CRUD DE CATEGORIAS


    private static void menuCategorias() {
        int opcao;
        do {
            System.out.println("\n--- MENU CATEGORIAS [Pessoa 2] ---");
            System.out.println("1 - Cadastrar categoria");
            System.out.println("2 - Alterar categoria");
            System.out.println("3 - Excluir categoria");
            System.out.println("4 - Listar categorias");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> cadastrarCategoria();
                case 2 -> alterarCategoria();
                case 3 -> excluirCategoria();
                case 4 -> listarCategorias();
                case 0 -> { }
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarCategoria() {
        String nome = lerTexto("Nome: ");
        String genero = lerTexto("Genero: ");

        Categoria categoria = new Categoria(nome, genero);
        categorias.add(categoria);
        log.registrar("Categoria cadastrada: " + nome);
        System.out.println("Categoria cadastrada com sucesso! " + categoria);
    }

    private static void alterarCategoria() {
        Categoria categoria = buscarCategoriaPorId(lerInt("ID da categoria: "));
        if (categoria == null) {
            System.out.println("Categoria nao encontrada.");
            return;
        }
        String genero = lerTexto("Novo genero (" + categoria.getGenero() + "): ");
        if (!genero.isEmpty()) categoria.setGenero(genero);

        log.registrar("Categoria alterada: " + categoria.getNome());
        System.out.println("Categoria atualizada: " + categoria);
    }

    private static void excluirCategoria() {
        Categoria categoria = buscarCategoriaPorId(lerInt("ID da categoria: "));
        if (categoria == null) {
            System.out.println("Categoria nao encontrada.");
            return;
        }
        categorias.remove(categoria);
        log.registrar("Categoria removida: " + categoria.getNome());
        System.out.println("Categoria removida com sucesso.");
    }

    private static void listarCategorias() {
        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
            return;
        }
        categorias.forEach(System.out::println);
    }

    private static Categoria buscarCategoriaPorId(int id) {
        for (Categoria c : categorias) {
            if (c.getId() == id) return c;
        }
        return null;
    }


    // [Daniel] LOCACOES (associacao Cliente-Locacao, regra de multa)


    private static void menuLocacoes() {
        int opcao;
        do {
            System.out.println("\n--- MENU LOCACOES [Pessoa 3] ---");
            System.out.println("1 - Realizar locacao");
            System.out.println("2 - Registrar devolucao");
            System.out.println("3 - Historico de locacoes");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> realizarLocacao();
                case 2 -> registrarDevolucao();
                case 3 -> listarLocacoes();
                case 0 -> { }
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void realizarLocacao() {
        try {
            Cliente cliente = buscarClientePorId(lerInt("ID do cliente: "));
            Filme filme = buscarFilme(lerInt("ID do filme: "));

            if (!filme.isDisponivel()) {
                throw new LocacaoInvalidaException("Filme '" + filme.getTitulo() + "' nao esta disponivel.");
            }

            filme.setDisponivel(false);
            Locacao locacao = new Locacao(cliente, filme);
            locacoes.add(locacao);
            log.registrar("Locacao realizada: " + locacao);
            System.out.println("Locacao realizada com sucesso! " + locacao);
        } catch (ClienteNaoEncontradoException | FilmeNaoEncontradoException | LocacaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void registrarDevolucao() {
        int id = lerInt("ID da locacao: ");
        for (Locacao locacao : locacoes) {
            if (locacao.getId() == id && locacao.isAtiva()) {
                int diasAtraso = lerInt("Dias de atraso (0 se devolvido no prazo): ");
                double multa = locacao.registrarDevolucao(diasAtraso); // [PESSOA 3] calculo de multa
                log.registrar("Devolucao registrada: " + locacao);
                System.out.println("Devolucao registrada com sucesso! Multa: R$" + multa);
                return;
            }
        }
        System.out.println("Locacao nao encontrada ou ja devolvida.");
    }

    private static void listarLocacoes() {
        if (locacoes.isEmpty()) {
            System.out.println("Nenhuma locacao registrada.");
            return;
        }
        locacoes.forEach(System.out::println);
    }

    private static Locacao buscarLocacaoPorId(int id) throws LocacaoInvalidaException {
        for (Locacao l : locacoes) {
            if (l.getId() == id) return l;
        }
        throw new LocacaoInvalidaException("Locacao com ID " + id + " nao encontrada.");
    }


    // [Daniel] PAGAMENTOS (PIX e Cartao implementam a interface Pagavel)

    private static void menuPagamentos() {
        int opcao;
        do {
            System.out.println("\n--- MENU PAGAMENTOS [Pessoa 3] ---");
            System.out.println("1 - Pagar via PIX");
            System.out.println("2 - Pagar via Cartao");
            System.out.println("3 - Cancelar pagamento");
            System.out.println("4 - Listar pagamentos");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> registrarPagamento("PIX");
                case 2 -> registrarPagamento("CARTAO");
                case 3 -> cancelarPagamento();
                case 4 -> listarPagamentos();
                case 0 -> { }
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void registrarPagamento(String forma) {
        try {
            Locacao locacao = buscarLocacaoPorId(lerInt("ID da locacao: "));
            double valor = lerDouble("Valor: ");
            if (valor <= 0) {
                throw new PagamentoException("Valor de pagamento invalido.");
            }

            // [Daniel] Polimorfismo: a variavel e Pagamento (abstrato),
            Pagamento pagamento = forma.equals("PIX") ? new Pix(locacao, valor) : new Cartao(locacao, valor);
            pagamento.processarPagamento();
            pagamentos.add(pagamento);
            log.registrar("Pagamento (" + forma + ") registrado para a locacao #" + locacao.getId());
        } catch (LocacaoInvalidaException | PagamentoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void cancelarPagamento() {
        int idLocacao = lerInt("ID da locacao do pagamento a cancelar: ");
        for (Pagamento pagamento : pagamentos) {
            if (pagamento.getLocacao().getId() == idLocacao) {
                pagamento.cancelar();
                log.registrar("Pagamento cancelado para a locacao #" + idLocacao);
                System.out.println("Pagamento cancelado com sucesso.");
                return;
            }
        }
        System.out.println("Pagamento nao encontrado.");
    }

    private static void listarPagamentos() {
        if (pagamentos.isEmpty()) {
            System.out.println("Nenhum pagamento registrado.");
            return;
        }
        for (Pagamento p : pagamentos) {
            System.out.println("Locacao #" + p.getLocacao().getId() + " | Valor: R$" + p.getValor()
                    + " | " + (p.isConfirmado() ? "Confirmado" : "Cancelado"));
        }
    }

    // [Kauan] RELATORIOS, LOGS, PERSISTENCIA E ENCERRAMENTO DO SISTEMA


    private static void menuRelatorios() {
        System.out.println("\n--- RELATORIOS [Pessoa 4] ---");
        System.out.println("Clientes cadastrados:     " + clientes.size());
        System.out.println("Funcionarios cadastrados: " + funcionarios.size());
        System.out.println("Filmes cadastrados:       " + filmes.size());
        System.out.println("Categorias cadastradas:   " + categorias.size());
        System.out.println("Locacoes registradas:     " + locacoes.size());
        System.out.println("Pagamentos registrados:   " + pagamentos.size());
        System.out.println("\n--- LOGS DO SISTEMA ---");
        log.exibirLogs();
    }

    private static void encerrarSistema() {
        persistencia.salvar(); // [PESSOA 4] simula a gravacao de clientes.json, filmes.json, etc.
        if (funcionarioLogado != null) {
            funcionarioLogado.realizarLogout();
        }
        log.registrar("Sistema encerrado.");
        System.out.println("Saindo do sistema. Ate logo!");
    }

    // [Kauan] Dados de exemplo apenas para facilitar os testes do grupo
    private static void seedDadosIniciais() {
        funcionarios.add(new Funcionario("Administrador", "admin", "admin", "Gerente"));
        categorias.add(new Categoria("Acao", "Aventura"));
        filmes.add(new FilmeFisico("Duro de Matar", "Acao"));
        filmes.add(new FilmeDigital("Matrix", "Ficcao Cientifica"));
        clientes.add(new Cliente("Joao Silva", "111.111.111-11", "11999990000"));
    }
}

// [Joao] MODELS: Pessoa (abstrata), Cliente, Funcionario

abstract class Pessoa {
    private static int proximoId = 1; // contador compartilhado entre todas as Pessoas (heranca)
    private final int id;
    private String nome;

    public Pessoa(String nome) {
        this.id = proximoId++;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public abstract String getTipo();
}

interface Autenticavel {
    boolean realizarLogin(String usuario, String senha);
    void realizarLogout();
}

class Cliente extends Pessoa {
    private String cpf;
    private String telefone;

    public Cliente(String nome, String cpf, String telefone) {
        super(nome);
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String getTipo() { return "Cliente"; }

    @Override
    public String toString() {
        return "#" + getId() + " | " + getNome() + " | CPF: " + cpf + " | Tel: " + telefone;
    }
}

class Funcionario extends Pessoa implements Autenticavel {
    private final String usuario;
    private final String senha;
    private String cargo;
    private boolean logado;

    public Funcionario(String nome, String usuario, String senha, String cargo) {
        super(nome);
        this.usuario = usuario;
        this.senha = senha;
        this.cargo = cargo;
        this.logado = false;
    }

    public String getUsuario() { return usuario; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public boolean isLogado() { return logado; }

    @Override
    public String getTipo() { return "Funcionario"; }

    @Override
    public boolean realizarLogin(String usuario, String senha) {
        if (this.usuario.equals(usuario) && this.senha.equals(senha)) {
            this.logado = true;
            return true;
        }
        return false;
    }

    @Override
    public void realizarLogout() {
        this.logado = false;
    }

    @Override
    public String toString() {
        return "#" + getId() + " | " + getNome() + " | Usuario: " + usuario + " | Cargo: " + cargo;
    }
}

class ClienteNaoEncontradoException extends Exception {
    public ClienteNaoEncontradoException(String mensagem) { super(mensagem); }
}

class LoginInvalidoException extends Exception {
    public LoginInvalidoException(String mensagem) { super(mensagem); }
}


// [Alessandra] MODELS: Filme (abstrata), FilmeFisico, FilmeDigital, Categoria


interface Reproduzivel {
    void reproduzir();
    void pausar();
}

abstract class Filme {
    private static int proximoId = 1;
    private final int id;
    private String titulo;
    private String categoria;
    private boolean disponivel;

    public Filme(String titulo, String categoria) {
        this.id = proximoId++;
        this.titulo = titulo;
        this.categoria = categoria;
        this.disponivel = true;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public abstract String getTipo();
}

// [Alessandra] Sobrescrita (@Override): cada subtipo reproduz de um jeito diferente
class FilmeFisico extends Filme implements Reproduzivel {
    public FilmeFisico(String titulo, String categoria) { super(titulo, categoria); }

    @Override
    public String getTipo() { return "Fisico"; }

    @Override
    public void reproduzir() { System.out.println("Inserindo a midia fisica e reproduzindo: " + getTitulo()); }

    @Override
    public void pausar() { System.out.println("Pausando a midia fisica: " + getTitulo()); }

    @Override
    public String toString() {
        return "#" + getId() + " | " + getTitulo() + " | Tipo: Fisico | Categoria: " + getCategoria()
                + " | " + (isDisponivel() ? "Disponivel" : "Locado");
    }
}

class FilmeDigital extends Filme implements Reproduzivel {
    public FilmeDigital(String titulo, String categoria) { super(titulo, categoria); }

    @Override
    public String getTipo() { return "Digital"; }

    @Override
    public void reproduzir() { System.out.println("Iniciando o streaming de: " + getTitulo()); }

    @Override
    public void pausar() { System.out.println("Pausando o streaming de: " + getTitulo()); }

    @Override
    public String toString() {
        return "#" + getId() + " | " + getTitulo() + " | Tipo: Digital | Categoria: " + getCategoria()
                + " | " + (isDisponivel() ? "Disponivel" : "Locado");
    }
}

class Categoria {
    private static int proximoId = 1;
    private final int id;
    private String nome;
    private String genero;

    public Categoria(String nome, String genero) {
        this.id = proximoId++;
        this.nome = nome;
        this.genero = genero;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    @Override
    public String toString() {
        return "#" + id + " | " + nome + " | Genero: " + genero;
    }
}

class FilmeNaoEncontradoException extends Exception {
    public FilmeNaoEncontradoException(String mensagem) { super(mensagem); }
}


// [Daniel] MODELS: Locacao, Pagamento (Pix, Cartao)


interface Pagavel {
    void processarPagamento();
}

class Locacao {
    private static int proximoId = 1;
    private final int id;
    private final Cliente cliente; // [PESSOA 3] Associacao: Cliente -------- Locacao
    private final Filme filme;
    private final Date dataLocacao;
    private double multa;
    private boolean ativa;

    public Locacao(Cliente cliente, Filme filme) {
        this.id = proximoId++;
        this.cliente = cliente;
        this.filme = filme;
        this.dataLocacao = new Date();
        this.ativa = true;
        this.multa = 0.0;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Filme getFilme() { return filme; }
    public boolean isAtiva() { return ativa; }
    public double getMulta() { return multa; }

    // [Daniel] Regra de negocio: multa de R$2,00 por dia de atraso na devolucao
    public double registrarDevolucao(int diasAtraso) {
        this.multa = diasAtraso > 0 ? diasAtraso * 2.0 : 0.0;
        this.ativa = false;
        this.filme.setDisponivel(true);
        return this.multa;
    }

    @Override
    public String toString() {
        return "#" + id + " | Cliente: " + cliente.getNome() + " | Filme: " + filme.getTitulo()
                + " | Data: " + dataLocacao
                + " | " + (ativa ? "Em andamento" : "Devolvida (multa R$" + multa + ")");
    }
}

abstract class Pagamento implements Pagavel {
    private final Locacao locacao;
    private final double valor;
    private boolean confirmado;

    public Pagamento(Locacao locacao, double valor) {
        this.locacao = locacao;
        this.valor = valor;
        this.confirmado = false;
    }

    public Locacao getLocacao() { return locacao; }
    public double getValor() { return valor; }
    public boolean isConfirmado() { return confirmado; }
    public void confirmar() { this.confirmado = true; }
    public void cancelar() { this.confirmado = false; }
}

// [Daniel] Sobrescrita: cada forma de pagamento processa de um jeito proprio
class Pix extends Pagamento {
    public Pix(Locacao locacao, double valor) { super(locacao, valor); }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via PIX processado. Valor: R$" + getValor());
        confirmar();
    }
}

class Cartao extends Pagamento {
    public Cartao(Locacao locacao, double valor) { super(locacao, valor); }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via Cartao processado. Valor: R$" + getValor());
        confirmar();
    }
}

class LocacaoInvalidaException extends Exception {
    public LocacaoInvalidaException(String mensagem) { super(mensagem); }
}

class PagamentoException extends Exception {
    public PagamentoException(String mensagem) { super(mensagem); }
}

// ============================================================================
// [Kauan] MODELS: PersistenciaDados, LogSistema


interface Persistivel {
    void salvar();
    void carregar();
}

class LogSistema {
    private final List<String> registros = new ArrayList<>();

    public void registrar(String mensagem) {
        registros.add("[LOG] " + new Date() + " - " + mensagem);
    }

    public void exibirLogs() {
        if (registros.isEmpty()) {
            System.out.println("Nenhum log registrado ainda.");
            return;
        }
        registros.forEach(System.out::println);
    }
}

// [Kauan]
class PersistenciaDados implements Persistivel {
    @Override
    public void salvar() {
        System.out.println("Dados salvos com sucesso (simulacao: clientes.json, filmes.json, "
                + "categorias.json, locacoes.json).");
    }

    @Override
    public void carregar() {
        System.out.println("Dados carregados com sucesso (simulacao).");
    }
}

class ArquivoNaoEncontradoException extends Exception {
    public ArquivoNaoEncontradoException(String mensagem) { super(mensagem); }
}