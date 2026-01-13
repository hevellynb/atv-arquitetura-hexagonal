package dominio;

public class Telefone {
    private Long idTelefone;
    private String numero;
    private String tipo;

    public Telefone(String numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNumero() {
        return numero;
    }

    public Long getIdTelefone() {
        return idTelefone;
    }
}
