package modelo;

public class Cliente extends Pessoa {

    private String cpfDocumento;

    public Cliente() {
        setTipo("CLIENTE");
    }

    public Cliente(int id, String nome, String telefone, String cpfDocumento) {
        super(id, nome, telefone, "CLIENTE");
        this.cpfDocumento = cpfDocumento;
    }

    public String getCpfDocumento() {
        return cpfDocumento;
    }

    public void setCpfDocumento(String cpfDocumento) {
        this.cpfDocumento = cpfDocumento;
    }

    @Override
    public String descreverResumo() {
        return "[CLIENTE] " + getNome() + " | CPF: " + cpfDocumento + " | Tel: " + getTelefone();
    }
}