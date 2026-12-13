# Sistema de Gerenciamento — Loja de Eletrônicos

Aplicação desktop em **Java Swing** desenvolvida para a disciplina de Programação no **Instituto Federal do Paraná (IFPR) — Campus Palmas**, seguindo a arquitetura **MVC** em camadas e persistência em banco de dados **MySQL** via **JDBC**.

---

## Funcionalidades Implementadas

- **Produtos:**
  - Cadastro de produtos com nome, categoria e preço (`TelaCadastroFrame`).
  - Listagem em `JTable`, busca por nome ou categoria, edição e exclusão (`TelaListagemFrame`).
  - Atualização da situação do produto (`DISPONIVEL` e `VENDIDO`).
- **Pessoas (Herança e Polimorfismo):**
  - Cadastro de **Clientes** (com CPF) e **Vendedores** (com matrícula e percentual de comissão) a partir da classe `Pessoa`.
  - Listagem unificada com resumo polimórfico (`descreverResumo()`).
- **Vendas:**
  - Registro de vendas selecionando produto, cliente e vendedor via `JComboBox`, registrando data/hora e valor total (`TelaVendaFrame`).
  - Bloqueio para produtos já vendidos (`VENDIDO`).
  - Encerramento de vendas (`ATIVA` para `ENCERRADA`) registrando a data de encerramento e devolvendo o produto para `DISPONIVEL`.

---

## Arquitetura e Estrutura do Projeto

```text
LojaEletronicos/
├── banco/
│   └── script.sql                  # Criação do banco, usuário dedicado, tabelas e dados iniciais
├── docs/                           # Diagramas UML e Modelo Entidade-Relacionamento (ER)
├── src/main/java/
│   ├── aplicacao/
│   │   └── Main.java               # Ponto de entrada da aplicação
│   ├── controlador/
│   │   └── LojaController.java     # Validações, regras de negócio e intermediação View <-> DAO
│   ├── modelo/
│   │   ├── Pessoa.java             # Classe base (nome, telefone, tipo)
│   │   ├── Cliente.java            # Subclasse de Pessoa (cpfDocumento)
│   │   ├── Vendedor.java           # Subclasse de Pessoa (matriculaVendedor, comissaoPercentual)
│   │   ├── Produto.java            # Entidade de produto e situação
│   │   └── Venda.java              # Entidade de venda e status da operação
│   ├── persistencia/
│   │   ├── Conexao.java            # Conexão JDBC com o MySQL
│   │   ├── PessoaDAO.java          # Persistência de pessoas (clientes e vendedores)
│   │   ├── ProdutoDAO.java         # Persistência de produtos e atualização de situação
│   │   └── VendaDAO.java           # Persistência e encerramento de vendas
│   └── visao/
│       ├── TelaListagemFrame.java  # Tela principal com JTable, busca, edição, exclusão e navegação
│       ├── TelaCadastroFrame.java  # Formulários de cadastro de produto, cliente e vendedor
│       └── TelaVendaFrame.java     # Registro, listagem e encerramento de vendas
├── nbactions.xml
├── pom.xml
└── README.md
```

---

## Tecnologias Utilizadas

- **Linguagem:** Java (JDK 17+)
- **Interface Gráfica:** Java Swing (Apache NetBeans GUI Builder)
- **Gerenciamento de Dependências:** Apache Maven (`mysql-connector-j`)
- **Banco de Dados:** MySQL Server 8.0+
- **Controle de Versão:** Git e GitHub

---

## Como Executar o Projeto

### 1. Pré-requisitos
- **JDK 17** ou superior instalado.
- **Apache NetBeans** com suporte a projetos Maven.
- **MySQL Server** em execução na porta `3306` e **MySQL Workbench** (ou cliente SQL).

### 2. Configurar o Banco de Dados
1. Abra o arquivo `banco/script.sql` no MySQL Workbench.
2. Execute todo o script. Ele criará o banco `loja_eletronicos`, o usuário dedicado `'loja_user'@'localhost'` (senha `loja_senha_123`), as tabelas `pessoa`, `produto` e `venda` com chaves estrangeiras e os registros iniciais de teste.

### 3. Abrir e Executar no NetBeans
1. Clone o repositório:
   ```bash
   git clone https://github.com/Diegokk4/loja-eletronicos.git
   ```
2. No NetBeans, vá em **File → Open Project...** e selecione a pasta `LojaEletronicos`.
3. Aguarde o Maven resolver as dependências e pressione **F6** (*Run Project*) ou execute `aplicacao.Main`.

---

## Diagramas e Documentação

Os diagramas UML e o modelo de banco de dados ficam armazenados na pasta `docs/`.

---

## Autor

- **Diego Oliveira Ricardo**
