package dominio;

import java.util.ArrayList;
import java.util.List;

public class Prontuario {
    private Long idProntuario;
    private Long idConsulta;
    private Double peso;
    private Double altura;
    private String descricaoSintomas;
    private String observacaoClinica;
    private List<Prescricao> prescricoes;
    private List<Long> idsExames;
    private String data;

    public Prontuario(Long idConsulta) {
        this.idConsulta = idConsulta;
        this.prescricoes = new ArrayList<>();
        this.idsExames = new ArrayList<>();
    }

    public Long getIdProntuario() { return idProntuario; }
    public void setIdProntuario(Long idProntuario) { this.idProntuario = idProntuario; }
    public Long getIdConsulta() { return idConsulta; }
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
    public Double getAltura() { return altura; }
    public void setAltura(Double altura) { this.altura = altura; }
    public String getDescricaoSintomas() { return descricaoSintomas; }
    public void setDescricaoSintomas(String descricaoSintomas) { this.descricaoSintomas = descricaoSintomas; }
    public String getObservacaoClinica() { return observacaoClinica; }
    public void setObservacaoClinica(String observacaoClinica) { this.observacaoClinica = observacaoClinica; }
    public List<Prescricao> getPrescricoes() { return prescricoes; }
    public void adicionarPrescricao(Prescricao prescricao) { this.prescricoes.add(prescricao); }
    public List<Long> getIdsExames() { return idsExames; }
    public void adicionarExame(Long idExame) { this.idsExames.add(idExame); }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
}
    public List<Exame> getExames() {
        return Collections.unmodifiableList(exames);
    }

    public List<Prescricao> getPrescricoes() {
        return Collections.unmodifiableList(prescricoes);
    }

    public Long getIdProntuario() {
        return idProntuario;
    }

    public Double getPeso() {
        return peso;
    }

    public Double getAltura() {
        return altura;
    }

    public String getDescricaoSintomas() {
        return descricaoSintomas;
    }

    public String getObservacaoClinica() {
        return observacaoClinica;
    }

    public Consulta getConsulta() {
        return consulta;
    }
}
