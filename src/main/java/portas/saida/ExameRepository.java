package portas.saida;

import dominio.Exame;
import java.util.List;
import java.util.Optional;

public interface ExameRepository {
    Exame salvar(Exame exame);
    Optional<Exame> buscarPorId(Long id);
    List<Exame> buscarTodos();
}
