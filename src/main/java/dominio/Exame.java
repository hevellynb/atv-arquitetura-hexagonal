package dominio;

public class Exame {
    private Long idExame;
    private String nome;
    private String descricao;

    public Exame(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getIdExame() { return idExame; }
    public void setIdExame(Long idExame) { this.idExame = idExame; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
}
    }
}
