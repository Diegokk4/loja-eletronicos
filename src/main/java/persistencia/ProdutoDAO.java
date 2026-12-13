package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Produto;

public class ProdutoDAO {

    public void inserir(Produto produto) throws SQLException {
        String sql = "INSERT INTO produto (nome, categoria, preco, situacao) VALUES (?, ?, ?, ?)";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, produto.getNome());
            ps.setString(2, produto.getCategoria());
            ps.setDouble(3, produto.getPreco());
            ps.setString(4, produto.getSituacao());
            ps.executeUpdate();
        }
    }

    public List<Produto> listarTodos() throws SQLException {
        String sql = "SELECT id, nome, categoria, preco, situacao FROM produto ORDER BY id";
        List<Produto> lista = new ArrayList<>();
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearProduto(rs));
            }
        }
        return lista;
    }

    public Produto buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, categoria, preco, situacao FROM produto WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearProduto(rs);
                }
            }
        }
        return null;
    }

    public List<Produto> buscarPorTexto(String termo) throws SQLException {
        String sql = "SELECT id, nome, categoria, preco, situacao FROM produto "
                   + "WHERE LOWER(nome) LIKE ? OR LOWER(categoria) LIKE ? ORDER BY id";
        List<Produto> lista = new ArrayList<>();
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String filtro = "%" + termo.toLowerCase() + "%";
            ps.setString(1, filtro);
            ps.setString(2, filtro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearProduto(rs));
                }
            }
        }
        return lista;
    }

    public void atualizar(Produto produto) throws SQLException {
        String sql = "UPDATE produto SET nome = ?, categoria = ?, preco = ?, situacao = ? WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, produto.getNome());
            ps.setString(2, produto.getCategoria());
            ps.setDouble(3, produto.getPreco());
            ps.setString(4, produto.getSituacao());
            ps.setInt(5, produto.getId());
            ps.executeUpdate();
        }
    }

    public void atualizarSituacao(int idProduto, String novaSituacao) throws SQLException {
        String sql = "UPDATE produto SET situacao = ? WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, novaSituacao);
            ps.setInt(2, idProduto);
            ps.executeUpdate();
        }
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM produto WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Produto mapearProduto(ResultSet rs) throws SQLException {
        return new Produto(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("categoria"),
                rs.getDouble("preco"),
                rs.getString("situacao")
        );
    }
}