# Diagrama de Classes - Projetojava

## Herança
Pessoa (abstract)
├── Cliente
└── Funcionario

Filme (abstract)
├── FilmeFisico
└── FilmeDigital

Pagamento
├── Pix
└── Cartao

## Composição
Locacao ◆────── ItemLocacao
Cliente ◆────── Endereco

## Agregação
Categoria ◇────── Filme

## Associação
Cliente ──────── Locacao

## Interfaces

Autenticavel
└── boolean realizarLogin(String usuario, String senha)
└── void realizarLogout()
└── implementada por: Funcionario

Reproduzivel
└── void reproduzir()
└── void pausar()
└── implementada por: FilmeDigital, FilmeFisico

Pagavel
└── void processarPagamento()
└── implementada por: Pix, Cartao

Persistivel
└── void salvar()
└── void carregar()
└── implementada por: PersistenciaDados

## MVC 1 — Cliente (Pessoa 1)
- Pessoa (abstract): nome, cpf, telefone, email
- Cliente extends Pessoa: id, dataCadastro, ativo, endereco
- Endereco: rua, numero, bairro, cidade, estado, cep
- ClienteController: ArrayList<Cliente>, CRUD completo
- ClienteView: menu, entradas do usuario

## MVC 2 — Funcionario (Pessoa 1)
- Funcionario extends Pessoa implements Autenticavel:
  id, usuario, senha, logado, cargo, permissoes
- Cargo: id, nome, descricao, salarioBase
- Permissao: nome, descricao
- FuncionarioController: ArrayList<Funcionario>, CRUD + login
- FuncionarioView: menu, tela de login

## MVC 3 — Filme (Pessoa 2)
- Filme (abstract): id, titulo, anoLancamento, categoria
- FilmeFisico extends Filme implements Reproduzivel:
  localizacao, estado
- FilmeDigital extends Filme implements Reproduzivel:
  urlStream, formato
- FilmeController: ArrayList<Filme>, CRUD completo
- FilmeView: menu, entradas do usuario

## MVC 4 — Categoria (Pessoa 2)
- Categoria: id, nome, descricao
- Genero: id, nome
- ClassificacaoIndicativa: id, faixa, descricao
- CategoriaController: ArrayList<Categoria>, CRUD completo
- CategoriaView: menu, entradas do usuario

## MVC 5 — Locacao (Pessoa 3)
- Locacao: id, cliente, itens, dataLocacao, dataDevolucao
- ItemLocacao: id, filme, valorUnitario
- Multa: id, valor, motivo, dataGeracao
- LocacaoController: ArrayList<Locacao>, CRUD + devolucao + multa
- LocacaoView: menu, entradas do usuario

## MVC 6 — Pagamento (Pessoa 3)
- Pagamento (abstract) implements Pagavel: id, valor, status
- Pix extends Pagamento: chave, qrCode
- Cartao extends Pagamento: numero, bandeira, parcelas
- PagamentoController: processar, confirmar, cancelar
- PagamentoView: menu, entradas do usuario

## MVC 7 — Sistema (Pessoa 4)
- Sistema: id, nome, versao
- Sessao: funcionarioLogado, dataHoraLogin
- Configuracao: chave, valor
- SistemaController: navegacao, sessao, configuracoes
- SistemaView: menu principal

## MVC 8 — Persistencia (Pessoa 4)
- PersistenciaDados implements Persistivel: salvar, carregar
- LogSistema: data, tipo, mensagem
- Backup: data, caminho
- PersistenciaController: salvar, carregar, backup, recuperar
- PersistenciaView: menu

## Exceptions
- ClienteNaoEncontradoException (Pessoa 1)
- LoginInvalidoException (Pessoa 1)
- LocacaoInvalidaException (Pessoa 3)
- PagamentoException (Pessoa 3)
- FilmeNaoEncontradoException (Pessoa 4)
- ArquivoNaoEncontradoException (Pessoa 4)

## Persistencia de Arquivos
- clientes.json
- filmes.json
- categorias.json
- locacoes.json
- logs.txt