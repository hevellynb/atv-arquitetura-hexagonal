package adaptadores;

import dominio.Medicamento;
import portas.MedicamentoRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MedicamentoRepositoryMemoria implements MedicamentoRepository {
    private Map<Long, Medicamento> medicamentos = new HashMap<>();
    private Long proximoId = 1L;

    @Override
    public Medicamento salvar(Medicamento medicamento) {
        if (medicamento.getIdMedicamento() == null) {
            medicamento.setIdMedicamento(proximoId++);
        }
        medicamentos.put(medicamento.getIdMedicamento(), medicamento);
        return medicamento;
    }

    @Override
    public Optional<Medicamento> buscarPorId(Long id) {
        return Optional.ofNullable(medicamentos.get(id));
    }

    @Override
    public List<Medicamento> buscarTodos() {
        return new ArrayList<>(medicamentos.values());
    }
}
