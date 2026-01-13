package dominio;

public class Exame {
    private Long idExame;
    private String nomeExame;

    public Exame(Long id, String nome) {
        this.idExame = id;
        this.nomeExame = nome;
    }

    public Long getIdExame() {
        return idExame;
    }

    public String getNomeExame() {
        return nomeExame;
    }
}
