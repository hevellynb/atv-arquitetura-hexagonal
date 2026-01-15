package aplicacao;

import dominio.Consulta;
import portas.ConsultaRepository;
import portas.ListarConsultasDoDiaUseCase;
import java.util.List;

public class ListarConsultasService implements ListarConsultasDoDiaUseCase {
    private ConsultaRepository consultaRepository;

    public ListarConsultasService(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    @Override
    public List<Consulta> listar(Long idMedico, String data) {
        return consultaRepository.buscarPorMedicoEData(idMedico, data);
    }
}
