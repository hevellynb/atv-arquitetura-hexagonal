package dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Prontuario {
    private Long idProntuario;
    private Double peso;
    private Double altura;
    private String descricaoSintomas;
    private String observacaoClinica;

    private Consulta consulta;

    private List<Exame> exames = new ArrayList<>();
    private List<Prescricao> prescricoes = new ArrayList<>();

    public Prontuario(Consulta consulta, Double peso, Double altura, String sintomas) {
        if (consulta == null) {
            throw new IllegalArgumentException("Prontuário deve estar vinculado a uma consulta.");
        }
        this.consulta = consulta;
        this.peso = peso;
        this.altura = altura;
        this.descricaoSintomas = sintomas;
    }

    public void solicitarExame(Exame exame) {
        if (exame != null) {
            this.exames.add(exame);
        }
    }

    public void adicionarPrescricao(Prescricao prescricao) {
        if (prescricao != null) {
            this.prescricoes.add(prescricao);
        }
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
