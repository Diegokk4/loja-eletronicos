package modelo;

public class Produto {

    private int id;
    private String nome;
    private String categoria;
    private double preco;
    private String situacao;

    public Produto() {
        this.situacao = "DISPONIVEL";
    }

    public Produto(int id, String nome, String categoria, double preco, String situacao) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.situacao = situacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    @Override
    public String toString() {
        return nome + " (" + situacao + ") - R$ " + String.format("%.2f", preco);
    }
}