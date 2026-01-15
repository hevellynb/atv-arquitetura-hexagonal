package adaptadores;

import dominio.Consulta;
import portas.ConsultaRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ConsultaRepositoryMemoria implements ConsultaRepository {
    private Map<Long, Consulta> consultas = new HashMap<>();
    private Long proximoId = 1L;

    @Override
    public Consulta salvar(Consulta consulta) {
        if (consulta.getIdConsulta() == null) {
            consulta.setIdConsulta(proximoId++);
        }
        consultas.put(consulta.getIdConsulta(), consulta);
        return consulta;
    }

    @Override
    public Optional<Consulta> buscarPorId(Long id) {
        return Optional.ofNullable(consultas.get(id));
    }

    @Override
    public List<Consulta> buscarPorMedicoEData(Long idMedico, String data) {
        return consultas.values().stream()
            .filter(c -> c.getIdMedico().equals(idMedico) && c.getData().equals(data))
            .collect(Collectors.toList());
    }
}
