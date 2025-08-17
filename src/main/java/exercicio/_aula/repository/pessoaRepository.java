package exercicio._aula.repository;

import exercicio._aula.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface pessoaRepository extends JpaRepository <Pessoa,Long> {

}
