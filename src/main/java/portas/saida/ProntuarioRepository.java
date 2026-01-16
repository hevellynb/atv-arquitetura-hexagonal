package portas.saida;

import dominio.Prontuario;
import java.util.Optional;

public interface ProntuarioRepository {
    Prontuario salvar(Prontuario prontuario);
    Optional<Prontuario> buscarPorConsultaId(Long idConsulta);
}
