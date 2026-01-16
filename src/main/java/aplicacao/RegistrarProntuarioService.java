package aplicacao;

import dominio.Prontuario;
import portas.entrada.RegistrarProntuarioUseCase;
import portas.saida.ProntuarioRepository;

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
