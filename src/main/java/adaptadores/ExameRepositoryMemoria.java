package adaptadores;

import dominio.Exame;
import portas.ExameRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ExameRepositoryMemoria implements ExameRepository {
    private Map<Long, Exame> exames = new HashMap<>();
    private Long proximoId = 1L;

    @Override
    public Exame salvar(Exame exame) {
        if (exame.getIdExame() == null) {
            exame.setIdExame(proximoId++);
        }
        exames.put(exame.getIdExame(), exame);
        return exame;
    }

    @Override
    public Optional<Exame> buscarPorId(Long id) {
        return Optional.ofNullable(exames.get(id));
    }

    @Override
    public List<Exame> buscarTodos() {
        return new ArrayList<>(exames.values());
    }
}
