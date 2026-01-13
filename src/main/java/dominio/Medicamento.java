package dominio;

public class Medicamento {
    private Long idMedicamento;
    private String nomeMedicamento;

    public Medicamento(Long id, String nome) {
        this.idMedicamento = id;
        this.nomeMedicamento = nome;
    }

    public String getNomeMedicamento() {
        return nomeMedicamento;
    }

    public Long getIdMedicamento() {
        return idMedicamento;
    }
}
