package portas.entrada;

import dominio.Consulta;
import java.util.List;

public interface ListarConsultasDoDiaUseCase {
    List<Consulta> listar(Long idMedico, String data);
}
