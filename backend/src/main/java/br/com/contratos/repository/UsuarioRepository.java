package br.com.contratos.repository;

import br.com.contratos.entity.Usuario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);


    @EntityGraph(attributePaths = "organizacao")  //Essa anotacao  serve para otimizar consultas no banco de dados, definindo quais relacionamentos de uma entidade devem ser carregados imediatamente (Eager) em uma consulta específica.
        //Ela resolve o famoso problema de consultas N+1, evitando que o sistema faça dezenas de SELECTs extras ao buscar uma lista de objetos que possuem relacionamentos configurados como preguiçosos (Lazy).
    Optional<Usuario> findComOrganizacaoById(Long id);
    //Busca um usuário pelo id jpa trazendo os dados da Orgnização  na mesma consulta
}
