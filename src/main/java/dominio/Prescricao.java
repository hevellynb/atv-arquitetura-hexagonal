package dominio;

public class Prescricao {
    private Long idPrescricao;
    private String dosagem;
    private String administracao;
    private String tempoDeUso;

    private Medicamento medicamento;

    public Prescricao(Medicamento medicamento, String dosagem, String administracao, String tempoDeUso) {
        this.medicamento = medicamento;
        this.dosagem = dosagem;
        this.administracao = administracao;
        this.tempoDeUso = tempoDeUso;
    }

    public String getDosagem() {
        return dosagem;
    }

    public Long getIdPrescricao() {
        return idPrescricao;
    }

    public String getAdministracao() {
        return administracao;
    }

    public String getTempoDeUso() {
        return tempoDeUso;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }
}
