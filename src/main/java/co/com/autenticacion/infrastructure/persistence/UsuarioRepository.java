
package co.com.autenticacion.infrastructure.persistence;

import co.com.autenticacion.domain.model.Usuario;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface UsuarioRepository extends ReactiveCrudRepository<Usuario, Long> {

    @Query("SELECT * FROM usuarios WHERE correo_electronico = :correo LIMIT 1")
    Mono<Usuario> findByCorreoElectronico(String correo);

    @Query("SELECT * FROM usuarios WHERE LOWER(nombres) LIKE LOWER(CONCAT('%', :nombres, '%'))")
    Flux<Usuario> findByNombresContaining(String nombres);
}
