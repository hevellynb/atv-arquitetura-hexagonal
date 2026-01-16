package portas.saida;

import dominio.Paciente;
import java.util.Optional;

public interface PacienteRepository {
    Paciente salvar(Paciente paciente);
    Optional<Paciente> buscarPorId(Long id);
}
