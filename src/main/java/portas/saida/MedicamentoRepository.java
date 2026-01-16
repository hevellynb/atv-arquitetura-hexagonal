package portas.saida;

import dominio.Medicamento;
import java.util.List;
import java.util.Optional;

public interface MedicamentoRepository {
    Medicamento salvar(Medicamento medicamento);
    Optional<Medicamento> buscarPorId(Long id);
    List<Medicamento> buscarTodos();
}
