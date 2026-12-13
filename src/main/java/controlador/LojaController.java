package controlador;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import modelo.Cliente;
import modelo.Pessoa;
import modelo.Produto;
import modelo.Venda;
import modelo.Vendedor;
import persistencia.PessoaDAO;
import persistencia.ProdutoDAO;
import persistencia.VendaDAO;

public class LojaController {

    private final ProdutoDAO produtoDAO = new ProdutoDAO();
    private final PessoaDAO pessoaDAO = new PessoaDAO();
    private final VendaDAO vendaDAO = new VendaDAO();

    public String cadastrarProduto(String nome, String categoria, String precoTexto) {
        if (nome == null || nome.trim().isEmpty() || categoria == null || categoria.trim().isEmpty()) {
            return "Preencha o nome e a categoria do produto.";
        }
        double preco;
        try {
            preco = Double.parseDouble(precoTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return "Informe um preco valido.";
        }
        if (preco <= 0) {
            return "O preco deve ser maior que zero.";
        }

        try {
            Produto produto = new Produto(0, nome.trim(), categoria.trim(), preco, "DISPONIVEL");
            produtoDAO.inserir(produto);
            return "Produto cadastrado com sucesso.";
        } catch (SQLException e) {
            return "Nao foi possivel cadastrar o produto. Verifique os dados e tente novamente.";
        }
    }

    public String editarProduto(int id, String nome, String categoria, String precoTexto, String situacao) {
        if (id <= 0) {
            return "Selecione um produto valido.";
        }
        if (nome == null || nome.trim().isEmpty() || categoria == null || categoria.trim().isEmpty()) {
            return "Preencha o nome e a categoria do produto.";
        }
        double preco;
        try {
            preco = Double.parseDouble(precoTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return "Informe um preco valido.";
        }
        if (preco <= 0) {
            return "O preco deve ser maior que zero.";
        }

        try {
            Produto produto = new Produto(id, nome.trim(), categoria.trim(), preco, situacao);
            produtoDAO.atualizar(produto);
            return "Produto atualizado com sucesso.";
        } catch (SQLException e) {
            return "Nao foi possivel atualizar o produto.";
        }
    }

    public String excluirProduto(int id) {
        if (id <= 0) {
            return "Selecione um produto para excluir.";
        }
        try {
            produtoDAO.remover(id);
            return "Produto removido com sucesso.";
        } catch (SQLException e) {
            return "Nao foi possivel excluir este produto pois ele pode estar vinculado a uma venda.";
        }
    }

    public List<Produto> listarProdutos() {
        try {
            return produtoDAO.listarTodos();
        } catch (SQLException e) {
            return Collections.emptyList();
        }
    }

    public List<Produto> buscarProdutos(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return listarProdutos();
        }
        try {
            return produtoDAO.buscarPorTexto(termo.trim());
        } catch (SQLException e) {
            return Collections.emptyList();
        }
    }

    public String cadastrarCliente(String nome, String telefone, String cpf) {
        if (nome == null || nome.trim().isEmpty() || telefone == null || telefone.trim().isEmpty()
                || cpf == null || cpf.trim().isEmpty()) {
            return "Preencha nome, telefone e CPF do cliente.";
        }
        try {
            Cliente cliente = new Cliente(0, nome.trim(), telefone.trim(), cpf.trim());
            pessoaDAO.inserir(cliente);
            return "Cliente cadastrado com sucesso.";
        } catch (SQLException e) {
            return "Nao foi possivel cadastrar o cliente. Confira se o CPF ja esta cadastrado.";
        }
    }

    public String cadastrarVendedor(String nome, String telefone, String matricula, String comissaoTexto) {
        if (nome == null || nome.trim().isEmpty() || telefone == null || telefone.trim().isEmpty()
                || matricula == null || matricula.trim().isEmpty()) {
            return "Preencha nome, telefone e matricula do vendedor.";
        }
        double comissao;
        try {
            comissao = Double.parseDouble(comissaoTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return "Informe um percentual de comissao valido.";
        }
        if (comissao < 0 || comissao > 100) {
            return "A comissao deve ficar entre 0% e 100%.";
        }

        try {
            Vendedor vendedor = new Vendedor(0, nome.trim(), telefone.trim(), matricula.trim(), comissao);
            pessoaDAO.inserir(vendedor);
            return "Vendedor cadastrado com sucesso.";
        } catch (SQLException e) {
            return "Nao foi possivel cadastrar o vendedor. Confira se a matricula ja existe.";
        }
    }

    public List<Pessoa> listarPessoas() {
        try {
            return pessoaDAO.listarTodas();
        } catch (SQLException e) {
            return Collections.emptyList();
        }
    }

    public String registrarVenda(int idProduto, int idCliente, int idVendedor, LocalDateTime dataVenda) {
        if (idProduto <= 0 || idCliente <= 0 || idVendedor <= 0) {
            return "Selecione produto, cliente e vendedor para registrar a venda.";
        }
        try {
            Produto produto = produtoDAO.buscarPorId(idProduto);
            if (produto == null) {
                return "Produto nao encontrado.";
            }
            if (!"DISPONIVEL".equalsIgnoreCase(produto.getSituacao())) {
                return "Operacao bloqueada: este produto ja esta indisponivel.";
            }
            Pessoa cliente = pessoaDAO.buscarPorId(idCliente);
            Pessoa vendedor = pessoaDAO.buscarPorId(idVendedor);
            if (!(cliente instanceof Cliente) || !(vendedor instanceof Vendedor)) {
                return "Selecione um cliente e um vendedor validos.";
            }

            LocalDateTime dataOperacao = dataVenda != null ? dataVenda : LocalDateTime.now();
            Venda venda = new Venda(0, idProduto, idCliente, idVendedor,
                    dataOperacao, null, "ATIVA", produto.getPreco());
            vendaDAO.inserir(venda);
            produtoDAO.atualizarSituacao(idProduto, "VENDIDO");
            return "Venda registrada com sucesso.";
        } catch (SQLException e) {
            return "Nao foi possivel registrar a venda.";
        }
    }

    public String encerrarVenda(int idVenda) {
        if (idVenda <= 0) {
            return "Selecione uma venda para encerrar.";
        }
        try {
            Venda venda = vendaDAO.buscarPorId(idVenda);
            if (venda == null) {
                return "Venda nao encontrada.";
            }
            if ("ENCERRADA".equalsIgnoreCase(venda.getStatusOperacao())) {
                return "Esta venda ja foi encerrada.";
            }
            vendaDAO.encerrarVenda(idVenda, LocalDateTime.now());
            produtoDAO.atualizarSituacao(venda.getIdProduto(), "DISPONIVEL");
            return "Venda encerrada e produto marcado como disponivel.";
        } catch (SQLException e) {
            return "Nao foi possivel encerrar a venda.";
        }
    }

    public List<Venda> listarVendas() {
        try {
            return vendaDAO.listarTodas();
        } catch (SQLException e) {
            return Collections.emptyList();
        }
    }
}