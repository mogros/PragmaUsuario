
package co.com.autenticacion.application.service;

import co.com.autenticacion.domain.model.Usuario;
import co.com.autenticacion.infrastructure.persistence.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    @Transactional
    public Mono<Usuario> registrar(Usuario usuario) {
        return repository.findByCorreoElectronico(usuario.getCorreoElectronico())
                .flatMap(existing -> Mono.<Usuario>error(new IllegalArgumentException("El correo ya está registrado")))
                .switchIfEmpty(repository.save(usuario))
                .cast(Usuario.class)
                .doOnSuccess(u -> {
                    if (u != null) log.info("Usuario registrado id={} correo={}", u.getId(), u.getCorreoElectronico());
                })
                .doOnError(e -> log.error("Error registrando usuario", e));
    }

    public Flux<Usuario> listarTodos() {
        return repository.findAll().doOnSubscribe(s -> log.info("Listando usuarios"));
    }

    public Mono<Usuario> obtenerPorId(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Usuario no encontrado")))
                .doOnSuccess(u -> log.info("Usuario obtenido id={}", id));
    }

    @Transactional
    public Mono<Usuario> actualizar(Long id, Usuario datos) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Usuario no encontrado")))
                .flatMap(actual -> {
                    actual.setNombres(datos.getNombres());
                    actual.setApellidos(datos.getApellidos());
                    actual.setFechaNacimiento(datos.getFechaNacimiento());
                    actual.setDireccion(datos.getDireccion());
                    actual.setTelefono(datos.getTelefono());
                    actual.setCorreoElectronico(datos.getCorreoElectronico());
                    actual.setSalarioBase(datos.getSalarioBase());
                    return repository.save(actual);
                })
                .doOnSuccess(u -> log.info("Usuario actualizado id={}", id));
    }

    @Transactional
    public Mono<Void> eliminar(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Usuario no encontrado")))
                .flatMap(u -> repository.deleteById(id))
                .doOnSuccess(v -> log.info("Usuario eliminado id={}", id));
    }

    public Flux<Usuario> buscarPorNombres(String nombres) {
        return repository.findByNombresContaining(nombres);
    }
}
