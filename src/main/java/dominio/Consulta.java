package dominio;

import java.time.LocalDateTime;

public class Consulta {
    private Long idConsulta;
    private LocalDateTime dataHora;
    private boolean novoPaciente;
    private boolean agendada;

    private Paciente paciente;
    private Medico medico;

    private Prontuario prontuario;

    public Consulta(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        if (paciente == null || medico == null) {
            throw new IllegalArgumentException("Consulta deve ter médico e paciente.");
        }
        this.paciente = paciente;
        this.medico = medico;
        this.dataHora = dataHora;
        this.agendada = true;
    }

    public void registrarProntuario(Prontuario prontuario) {
        this.prontuario = prontuario;
        this.agendada = false; // Consulta realizada
    }

    public Long getIdConsulta() {
        return idConsulta;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public boolean isNovoPaciente() {
        return novoPaciente;
    }

    public boolean isAgendada() {
        return agendada;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public Prontuario getProntuario() {
        return prontuario;
    }
}
