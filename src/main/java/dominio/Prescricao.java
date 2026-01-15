package dominio;

public class Prescricao {
    private Long idPrescricao;
    private Long idMedicamento;
    private String dosagem;
    private String administracao;
    private String tempoUso;

    public Prescricao(Long idMedicamento, String dosagem, String administracao, String tempoUso) {
        this.idMedicamento = idMedicamento;
        this.dosagem = dosagem;
        this.administracao = administracao;
        this.tempoUso = tempoUso;
    }

    public Long getIdPrescricao() { return idPrescricao; }
    public void setIdPrescricao(Long idPrescricao) { this.idPrescricao = idPrescricao; }
    public Long getIdMedicamento() { return idMedicamento; }
    public String getDosagem() { return dosagem; }
    public String getAdministracao() { return administracao; }
    public String getTempoUso() { return tempoUso; }
}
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
