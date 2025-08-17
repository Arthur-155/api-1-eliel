package exercicio._aula.services;

import exercicio._aula.Pessoa;
import exercicio._aula.repository.pessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class pessoaService {

    private final pessoaRepository repository;

    public pessoaService(pessoaRepository repository) {
        this.repository = repository;
    }

    public Pessoa criarPessoa(Pessoa pessoa) {
        return repository.save(pessoa);
    }

    public List<Pessoa> buscarPessoa() {
        return repository.findAll();
    }
}
