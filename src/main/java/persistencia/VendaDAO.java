package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import modelo.Venda;

public class VendaDAO {

    public void inserir(Venda venda) throws SQLException {
        String sql = "INSERT INTO venda (id_produto, id_cliente, id_vendedor, data_venda, status_operacao, valor_total) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, venda.getIdProduto());
            ps.setInt(2, venda.getIdCliente());
            ps.setInt(3, venda.getIdVendedor());
            LocalDateTime data = venda.getDataVenda() != null ? venda.getDataVenda() : LocalDateTime.now();
            ps.setTimestamp(4, Timestamp.valueOf(data));
            ps.setString(5, venda.getStatusOperacao());
            ps.setDouble(6, venda.getValorTotal());
            ps.executeUpdate();
        }
    }

    public List<Venda> listarTodas() throws SQLException {
        String sql = "SELECT id, id_produto, id_cliente, id_vendedor, data_venda, data_encerramento, status_operacao, valor_total "
                   + "FROM venda ORDER BY id DESC";
        List<Venda> lista = new ArrayList<>();
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Timestamp tsVenda = rs.getTimestamp("data_venda");
                Timestamp tsEnc = rs.getTimestamp("data_encerramento");
                lista.add(new Venda(
                        rs.getInt("id"),
                        rs.getInt("id_produto"),
                        rs.getInt("id_cliente"),
                        rs.getInt("id_vendedor"),
                        tsVenda != null ? tsVenda.toLocalDateTime() : null,
                        tsEnc != null ? tsEnc.toLocalDateTime() : null,
                        rs.getString("status_operacao"),
                        rs.getDouble("valor_total")
                ));
            }
        }
        return lista;
    }

    public Venda buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, id_produto, id_cliente, id_vendedor, data_venda, data_encerramento, status_operacao, valor_total "
                   + "FROM venda WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Timestamp tsVenda = rs.getTimestamp("data_venda");
                    Timestamp tsEnc = rs.getTimestamp("data_encerramento");
                    return new Venda(
                            rs.getInt("id"),
                            rs.getInt("id_produto"),
                            rs.getInt("id_cliente"),
                            rs.getInt("id_vendedor"),
                            tsVenda != null ? tsVenda.toLocalDateTime() : null,
                            tsEnc != null ? tsEnc.toLocalDateTime() : null,
                            rs.getString("status_operacao"),
                            rs.getDouble("valor_total")
                    );
                }
            }
        }
        return null;
    }

    public void encerrarVenda(int idVenda, LocalDateTime dataEncerramento) throws SQLException {
        String sql = "UPDATE venda SET status_operacao = 'ENCERRADA', data_encerramento = ? WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(dataEncerramento));
            ps.setInt(2, idVenda);
            ps.executeUpdate();
        }
    }
}