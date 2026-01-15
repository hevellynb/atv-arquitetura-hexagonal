package dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente {
    private Long idPaciente;
    private String nome;
    private String dataNascimento;
    private String cpf;
    private boolean pacienteNovo;

    private Endereco endereco;
    private List<Telefone> telefones;
    private PlanoSaude planoSaude;

    public Paciente(String nome, String dataNascimento, String cpf, boolean pacienteNovo) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.pacienteNovo = pacienteNovo;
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

    public Long getIdPaciente() { return idPaciente; }
    public void setIdPaciente(Long idPaciente) { this.idPaciente = idPaciente; }
    public String getNome() { return nome; }
    public String getDataNascimento() { return dataNascimento; }
    public String getCpf() { return cpf; }
    public boolean isPacienteNovo() { return pacienteNovo; }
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
