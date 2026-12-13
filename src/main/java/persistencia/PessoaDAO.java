package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;
import modelo.Pessoa;
import modelo.Vendedor;

public class PessoaDAO {

    public void inserir(Pessoa pessoa) throws SQLException {
        String sql = "INSERT INTO pessoa (nome, telefone, tipo, cpf_documento, matricula_vendedor, comissao_percentual) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getTelefone());
            ps.setString(3, pessoa.getTipo());

            if (pessoa instanceof Cliente cliente) {
                ps.setString(4, cliente.getCpfDocumento());
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.DECIMAL);
            } else if (pessoa instanceof Vendedor vendedor) {
                ps.setNull(4, Types.VARCHAR);
                ps.setString(5, vendedor.getMatriculaVendedor());
                ps.setDouble(6, vendedor.getComissaoPercentual());
            } else {
                ps.setNull(4, Types.VARCHAR);
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.DECIMAL);
            }
            ps.executeUpdate();
        }
    }

    public List<Pessoa> listarTodas() throws SQLException {
        String sql = "SELECT id, nome, telefone, tipo, cpf_documento, matricula_vendedor, comissao_percentual "
                   + "FROM pessoa ORDER BY id";
        List<Pessoa> lista = new ArrayList<>();
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String tipo = rs.getString("tipo");
                if ("VENDEDOR".equalsIgnoreCase(tipo)) {
                    lista.add(new Vendedor(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("telefone"),
                            rs.getString("matricula_vendedor"),
                            rs.getDouble("comissao_percentual")
                    ));
                } else {
                    lista.add(new Cliente(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("telefone"),
                            rs.getString("cpf_documento")
                    ));
                }
            }
        }
        return lista;
    }

    public Pessoa buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, telefone, tipo, cpf_documento, matricula_vendedor, comissao_percentual "
                   + "FROM pessoa WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String tipo = rs.getString("tipo");
                    if ("VENDEDOR".equalsIgnoreCase(tipo)) {
                        return new Vendedor(
                                rs.getInt("id"),
                                rs.getString("nome"),
                                rs.getString("telefone"),
                                rs.getString("matricula_vendedor"),
                                rs.getDouble("comissao_percentual")
                        );
                    }
                    return new Cliente(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("telefone"),
                            rs.getString("cpf_documento")
                    );
                }
            }
        }
        return null;
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM pessoa WHERE id = ?";
        Conexao conexao = new Conexao();
        try (Connection conn = conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}