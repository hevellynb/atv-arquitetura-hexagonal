package dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente {
    private Long idPaciente;
    private String nomeCrianca;
    private String nomeResponsavel;
    private LocalDate dataNascimento;
    private String sexo;

    private Endereco endereco;
    private List<Telefone> telefones;
    private PlanoSaude planoSaude;

    public Paciente(String nomeCrianca, String nomeResponsavel, LocalDate dataNascimento) {
        this.nomeCrianca = nomeCrianca;
        this.nomeResponsavel = nomeResponsavel;
        this.dataNascimento = dataNascimento;
        this.telefones = new ArrayList<>();
    }

    public void associarPlanoSaude(PlanoSaude plano) {
        this.planoSaude = plano;
    }

    public boolean temPlanoSaude() {
        return this.planoSaude != null;
    }

    public void adicionarTelefone(Telefone telefone) {
        this.telefones.add(telefone);
    }

    public Long getIdPaciente() {
        return idPaciente;
    }

    public String getNomeCrianca() {
        return nomeCrianca;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getNomeResponsavel() {
        return nomeResponsavel;
    }

    public String getSexo() {
        return sexo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    public PlanoSaude getPlanoSaude() {
        return planoSaude;
    }
}
