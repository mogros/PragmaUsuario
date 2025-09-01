
package co.com.autenticacion.application.service;

import co.com.autenticacion.domain.model.Usuario;
import co.com.autenticacion.infrastructure.persistence.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

public class UsuarioServiceUnitTests {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    private Usuario buildUsuario(Long id, String correo) {
        return Usuario.builder()
                .id(id)
                .nombres("Mario")
                .apellidos("Vasquez")
                .fechaNacimiento(LocalDate.of(1990,5,12))
                .direccion("Av. Primavera 123")
                .telefono("987654321")
                .correoElectronico(correo)
                .salarioBase(new BigDecimal("4500.00"))
                .build();
    }

    @Test
    void insertar_ok() {
        Usuario nuevo = buildUsuario(null, "mario@test.com");
        Usuario guardado = buildUsuario(1L, "mario@test.com");

        when(repository.findByCorreoElectronico("mario@test.com")).thenReturn(Mono.empty());
        when(repository.save(any(Usuario.class))).thenReturn(Mono.just(guardado));

        StepVerifier.create(service.registrar(nuevo))
                .expectNextMatches(u -> u.getId() == 1L && "mario@test.com".equals(u.getCorreoElectronico()))
                .verifyComplete();
    }

    @Test
    void insertar_correo_repetido() {
        Usuario nuevo = buildUsuario(null, "mario@test.com");
        when(repository.findByCorreoElectronico("mario@test.com")).thenReturn(Mono.just(buildUsuario(2L, "mario@test.com")));

        StepVerifier.create(service.registrar(nuevo))
                .expectErrorMatches(e -> e instanceof IllegalArgumentException &&
                        e.getMessage().contains("El correo ya está registrado"))
                .verify();
    }

    @Test
    void actualizar_ok() {
        Usuario actual = buildUsuario(1L, "mario@test.com");
        Usuario cambios = buildUsuario(1L, "mario@test.com");
        cambios.setNombres("Mario A.");
        when(repository.findById(1L)).thenReturn(Mono.just(actual));
        when(repository.save(any(Usuario.class))).thenReturn(Mono.just(cambios));

        StepVerifier.create(service.actualizar(1L, cambios))
                .expectNextMatches(u -> "Mario A.".equals(u.getNombres()))
                .verifyComplete();
    }

    @Test
    void eliminar_ok() {
        when(repository.findById(1L)).thenReturn(Mono.just(buildUsuario(1L, "mario@test.com")));
        when(repository.deleteById(1L)).thenReturn(Mono.empty());

        StepVerifier.create(service.eliminar(1L))
                .verifyComplete();
    }

    @Test
    void listar_y_obtener_ok() {
        when(repository.findAll()).thenReturn(Flux.fromIterable(List.of(
                buildUsuario(1L, "a@test.com"),
                buildUsuario(2L, "b@test.com")
        )));
        when(repository.findById(1L)).thenReturn(Mono.just(buildUsuario(1L, "a@test.com")));

        StepVerifier.create(service.listarTodos().collectList())
                .expectNextMatches(list -> list.size() == 2)
                .verifyComplete();

        StepVerifier.create(service.obtenerPorId(1L))
                .expectNextMatches(u -> u.getId() == 1L && "a@test.com".equals(u.getCorreoElectronico()))
                .verifyComplete();
    }
}
