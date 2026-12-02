package escola;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class Rotas {
    private final Catalogo catalogo;

    public Rotas(Catalogo catalogo) {
        this.catalogo = catalogo;
    }

    @GetMapping("/public/ola")
    public String ola() {
        return "Olá!";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String painel() {
        return "Painel administrativo";
    }

    @Operation(summary = "Buscar um produto pelo código")
    @ApiResponse(responseCode = "200", description = "Produto encontrado")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    @GetMapping("/produtos/{id}")
    public ResponseEntity<String> produto(@PathVariable int id) {
        String nome = catalogo.buscarProduto(id);
        if (nome == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(nome);
    }
}
