package aplicacao;

import dominio.Prontuario;
import portas.ProntuarioRepository;
import portas.RegistrarProntuarioUseCase;

public class RegistrarProntuarioService implements RegistrarProntuarioUseCase {
    private ProntuarioRepository prontuarioRepository;

    public RegistrarProntuarioService(ProntuarioRepository prontuarioRepository) {
        this.prontuarioRepository = prontuarioRepository;
    }

    @Override
    public Prontuario registrar(Prontuario prontuario) {
        return prontuarioRepository.salvar(prontuario);
    }
}
