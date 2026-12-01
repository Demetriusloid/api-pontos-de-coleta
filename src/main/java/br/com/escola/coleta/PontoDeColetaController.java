package br.com.escola.coleta;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pontos-de-coleta")
public class PontoDeColetaController {
    private final PontoDeColetaService service;
    public PontoDeColetaController(PontoDeColetaService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PontoDeColeta criar(@Valid @RequestBody PontoDeColetaRequest request) { return service.criar(request); }
    @GetMapping
    public List<PontoDeColeta> listar() { return service.listar(); }
    @GetMapping("/{id}")
    public PontoDeColeta buscar(@PathVariable Long id) { return service.buscar(id); }
    @PutMapping("/{id}")
    public PontoDeColeta atualizar(@PathVariable Long id, @Valid @RequestBody PontoDeColetaRequest request) { return service.atualizar(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) { service.excluir(id); }
}
