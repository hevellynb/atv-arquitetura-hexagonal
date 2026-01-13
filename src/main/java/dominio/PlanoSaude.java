package dominio;

public class PlanoSaude {
    private Long idPlanoSaude;
    private String nomePlano;

    public PlanoSaude(Long id, String nome) {
        this.idPlanoSaude = id;
        this.nomePlano = nome;
    }

    public Long getIdPlanoSaude() {
        return idPlanoSaude;
    }

    public String getNomePlano() {
        return nomePlano;
    }
}
