package adaptadores;

import dominio.Prontuario;
import portas.ProntuarioRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ProntuarioRepositoryMemoria implements ProntuarioRepository {
    private Map<Long, Prontuario> prontuarios = new HashMap<>();
    private Long proximoId = 1L;

    @Override
    public Prontuario salvar(Prontuario prontuario) {
        if (prontuario.getIdProntuario() == null) {
            prontuario.setIdProntuario(proximoId++);
        }
        prontuarios.put(prontuario.getIdProntuario(), prontuario);
        return prontuario;
    }

    @Override
    public Optional<Prontuario> buscarPorConsultaId(Long idConsulta) {
        return prontuarios.values().stream()
            .filter(p -> p.getIdConsulta().equals(idConsulta))
            .findFirst();
    }
}
