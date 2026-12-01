package br.com.escola.coleta;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PontoDeColetaService {
    private final PontoDeColetaRepository repository;
    public PontoDeColetaService(PontoDeColetaRepository repository) { this.repository = repository; }

    public List<PontoDeColeta> listar() { return repository.findAll(); }
    public PontoDeColeta buscar(Long id) { return repository.findById(id).orElseThrow(() -> naoEncontrado()); }
    public PontoDeColeta criar(PontoDeColetaRequest request) { return repository.save(mapear(new PontoDeColeta(), request)); }
    public PontoDeColeta atualizar(Long id, PontoDeColetaRequest request) {
        PontoDeColeta ponto = buscar(id);
        return repository.save(mapear(ponto, request));
    }
    public void excluir(Long id) { repository.delete(buscar(id)); }
    private PontoDeColeta mapear(PontoDeColeta ponto, PontoDeColetaRequest request) {
        ponto.setNome(request.nome().trim());
        ponto.setEndereco(request.endereco().trim());
        ponto.setBairro(request.bairro().trim());
        ponto.setMaterialAceito(request.materialAceito());
        return ponto;
    }
    private ResponseStatusException naoEncontrado() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Ponto de coleta não encontrado");
    }
}
