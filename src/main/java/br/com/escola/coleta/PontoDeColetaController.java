package br.com.escola.coleta;

import jakarta.validation.Valid;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pontos-de-coleta")
public class PontoDeColetaController {
    private final ConcurrentMap<UUID, PontoDeColeta> pontos = new ConcurrentHashMap<>();

    @GetMapping
    public List<PontoDeColeta> listar(@RequestParam(required = false) MaterialAceito materialAceito,
                                      @RequestParam(required = false) String bairro) {
        return pontos.values().stream()
                .filter(p -> materialAceito == null || p.materialAceito() == materialAceito)
                .filter(p -> bairro == null || p.bairro().toLowerCase().contains(bairro.trim().toLowerCase()))
                .sorted(Comparator.comparing(PontoDeColeta::id)).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PontoDeColeta criar(@Valid @RequestBody PontoDeColetaRequest request) {
        PontoDeColeta ponto = converter(UUID.randomUUID(), request);
        pontos.put(ponto.id(), ponto);
        return ponto;
    }

    @GetMapping("/{id}")
    public PontoDeColeta buscar(@PathVariable UUID id) { return buscarExistente(id); }

    @PutMapping("/{id}")
    public PontoDeColeta atualizar(@PathVariable UUID id, @Valid @RequestBody PontoDeColetaRequest request) {
        buscarExistente(id);
        PontoDeColeta ponto = converter(id, request);
        pontos.put(id, ponto);
        return ponto;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable UUID id) {
        if (pontos.remove(id) == null) throw naoEncontrado();
    }

    private PontoDeColeta buscarExistente(UUID id) {
        PontoDeColeta ponto = pontos.get(id);
        if (ponto == null) throw naoEncontrado();
        return ponto;
    }

    private PontoDeColeta converter(UUID id, PontoDeColetaRequest r) {
        return new PontoDeColeta(id, r.nome().trim(), r.endereco().trim(), r.bairro().trim(), r.materialAceito());
    }

    private ResponseStatusException naoEncontrado() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Ponto de coleta não encontrado");
    }
}
