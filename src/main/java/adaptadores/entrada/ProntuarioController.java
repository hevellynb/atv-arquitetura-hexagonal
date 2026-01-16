package adaptadores.entrada;

import aplicacao.RegistrarProntuarioService;
import aplicacao.ListarConsultasService;
import dominio.Prontuario;
import dominio.Consulta;
import portas.saida.ProntuarioRepository;
import portas.saida.ConsultaRepository;
import java.util.List;

public class ProntuarioController {
    private RegistrarProntuarioService registrarProntuarioService;
    private ListarConsultasService listarConsultasService;

    public ProntuarioController(ProntuarioRepository prontuarioRepo, ConsultaRepository consultaRepo) {
        this.registrarProntuarioService = new RegistrarProntuarioService(prontuarioRepo);
        this.listarConsultasService = new ListarConsultasService(consultaRepo);
    }

    public Prontuario registrarProntuario(Prontuario prontuario) {
        return registrarProntuarioService.registrar(prontuario);
    }

    public List<Consulta> listarConsultasDoDia(Long idMedico, String data) {
        return listarConsultasService.listar(idMedico, data);
    }
}
