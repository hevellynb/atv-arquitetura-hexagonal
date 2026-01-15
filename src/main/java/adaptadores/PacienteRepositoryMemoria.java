package adaptadores;

import dominio.Paciente;
import portas.PacienteRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PacienteRepositoryMemoria implements PacienteRepository {
    private Map<Long, Paciente> pacientes = new HashMap<>();
    private Long proximoId = 1L;

    @Override
    public Paciente salvar(Paciente paciente) {
        if (paciente.getIdPaciente() == null) {
            paciente.setIdPaciente(proximoId++);
        }
        pacientes.put(paciente.getIdPaciente(), paciente);
        return paciente;
    }

    @Override
    public Optional<Paciente> buscarPorId(Long id) {
        return Optional.ofNullable(pacientes.get(id));
    }
}
