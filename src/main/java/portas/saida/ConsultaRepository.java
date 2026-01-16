package portas.saida;

import dominio.Consulta;
import java.util.List;
import java.util.Optional;

public interface ConsultaRepository {
    Consulta salvar(Consulta consulta);
    Optional<Consulta> buscarPorId(Long id);
    List<Consulta> buscarPorMedicoEData(Long idMedico, String data);
}
