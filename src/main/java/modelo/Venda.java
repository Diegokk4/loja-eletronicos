package modelo;

import java.time.LocalDateTime;

public class Venda {

    private int id;
    private int idProduto;
    private int idCliente;
    private int idVendedor;
    private LocalDateTime dataVenda;
    private LocalDateTime dataEncerramento;
    private String statusOperacao;
    private double valorTotal;

    public Venda() {
        this.statusOperacao = "ATIVA";
    }

    public Venda(int id, int idProduto, int idCliente, int idVendedor,
                 LocalDateTime dataVenda, LocalDateTime dataEncerramento,
                 String statusOperacao, double valorTotal) {
        this.id = id;
        this.idProduto = idProduto;
        this.idCliente = idCliente;
        this.idVendedor = idVendedor;
        this.dataVenda = dataVenda;
        this.dataEncerramento = dataEncerramento;
        this.statusOperacao = statusOperacao;
        this.valorTotal = valorTotal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(int idVendedor) {
        this.idVendedor = idVendedor;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public LocalDateTime getDataEncerramento() {
        return dataEncerramento;
    }

    public void setDataEncerramento(LocalDateTime dataEncerramento) {
        this.dataEncerramento = dataEncerramento;
    }

    public String getStatusOperacao() {
        return statusOperacao;
    }

    public void setStatusOperacao(String statusOperacao) {
        this.statusOperacao = statusOperacao;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}