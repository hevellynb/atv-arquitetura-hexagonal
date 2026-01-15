package dominio;

public class Medicamento {
    private Long idMedicamento;
    private String nome;
    private String descricao;

    public Medicamento(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getIdMedicamento() { return idMedicamento; }
    public void setIdMedicamento(Long idMedicamento) { this.idMedicamento = idMedicamento; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
}
    }
}
