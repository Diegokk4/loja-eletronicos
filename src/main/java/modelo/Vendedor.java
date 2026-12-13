package modelo;

public class Vendedor extends Pessoa {

    private String matriculaVendedor;
    private double comissaoPercentual;

    public Vendedor() {
        setTipo("VENDEDOR");
    }

    public Vendedor(int id, String nome, String telefone, String matriculaVendedor, double comissaoPercentual) {
        super(id, nome, telefone, "VENDEDOR");
        this.matriculaVendedor = matriculaVendedor;
        this.comissaoPercentual = comissaoPercentual;
    }

    public String getMatriculaVendedor() {
        return matriculaVendedor;
    }

    public void setMatriculaVendedor(String matriculaVendedor) {
        this.matriculaVendedor = matriculaVendedor;
    }

    public double getComissaoPercentual() {
        return comissaoPercentual;
    }

    public void setComissaoPercentual(double comissaoPercentual) {
        this.comissaoPercentual = comissaoPercentual;
    }

    @Override
    public String descreverResumo() {
        return "[VENDEDOR] " + getNome() + " | Matricula: " + matriculaVendedor
                + " | Comissao: " + comissaoPercentual + "% | Tel: " + getTelefone();
    }
}