
package co.com.autenticacion.infrastructure.web;

import co.com.autenticacion.application.service.UsuarioService;
import co.com.autenticacion.domain.model.Usuario;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Usuario> crear(@Valid @RequestBody Usuario usuario) {
        return service.registrar(usuario);
    }

    @GetMapping
    public Flux<Usuario> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Mono<Usuario> obtener(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @GetMapping("/buscar")
    public Flux<Usuario> buscarPorNombres(@RequestParam String nombres) {
        return service.buscarPorNombres(nombres);
    }

    @PutMapping("/{id}")
    public Mono<Usuario> actualizar(@PathVariable Long id, @Valid @RequestBody Usuario usuario) {
        return service.actualizar(id, usuario);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}
