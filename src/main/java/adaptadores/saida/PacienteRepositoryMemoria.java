package adaptadores.saida;

import dominio.Paciente;
import portas.saida.PacienteRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PacienteRepositoryMemoria implements PacienteRepository {
    private Map<Long, Paciente> database = new HashMap<>();
    private Long idCounter = 1L;

    @Override
    public Paciente save(Paciente paciente) {
        if (paciente.getIdPaciente() == null) {
            paciente.setIdPaciente(idCounter++);
        }
        database.put(paciente.getIdPaciente(), paciente);
        return paciente;
    }

    @Override
    public Optional<Paciente> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public void delete(Long id) {
        database.remove(id);
    }

    // ...other methods...
}