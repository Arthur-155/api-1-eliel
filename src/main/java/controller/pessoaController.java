package controller;

import exercicio._aula.Pessoa;
import exercicio._aula.services.pessoaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoa")

public class pessoaController {

    private final pessoaService service;

    public pessoaController(pessoaService service){
        this.service = service;
    }

    @PostMapping
    public Pessoa CriarPessoa(@RequestBody  Pessoa pessoa){
        return service.criarPessoa(pessoa);
    }

    @GetMapping
    public List<Pessoa> buscarPessoa(){
        return service.buscarPessoa();
    }
}
