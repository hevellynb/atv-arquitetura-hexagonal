package dominio;

public class Medico {
    private Long idMedico;
    private String nomeMedico;
    private String crm;

    public Medico(String nomeMedico, String crm) {
        this.nomeMedico = nomeMedico;
        this.crm = crm;
    }

    public Long getIdMedico() {
        return idMedico;
    }

    public String getNomeMedico() {
        return nomeMedico;
    }

    public String getCrm() {
        return crm;
    }

    public void setIdMedico(Long idMedico) {
        this.idMedico = idMedico;
    }
}
