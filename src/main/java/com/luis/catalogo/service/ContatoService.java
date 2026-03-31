package com.luis.catalogo.service;

import com.luis.catalogo.dto.ContatoRequest;
import com.luis.catalogo.dto.ContatoResponse;
import com.luis.catalogo.model.Contato;
import com.luis.catalogo.repository.ContatoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ContatoService {

    private final ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository) {
        this.contatoRepository = contatoRepository;
    }

    public List<ContatoResponse> listarTodos() {
        return contatoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ContatoResponse buscarPorId(Long id) {
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contato não encontrado"));
        return toResponse(contato);
    }

    public ContatoResponse criar(ContatoRequest request) {
        Contato contato = new Contato();
        contato.setNome(request.nome());
        contato.setEmail(request.email());
        contato.setTelefone(request.telefone());

        Contato salvo = contatoRepository.save(contato);
        return toResponse(salvo);
    }

    public ContatoResponse atualizar(Long id, ContatoRequest request) {
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contato não encontrado"));

        contato.setNome(request.nome());
        contato.setEmail(request.email());
        contato.setTelefone(request.telefone());

        Contato atualizado = contatoRepository.save(contato);
        return toResponse(atualizado);
    }

    public void deletar(Long id) {
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contato não encontrado"));
        contatoRepository.delete(contato);
    }

    public List<ContatoResponse> pesquisarPorNome(String nome) {
        return contatoRepository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ContatoResponse toResponse(Contato contato) {
        return new ContatoResponse(
                contato.getId(),
                contato.getNome(),
                contato.getEmail(),
                contato.getTelefone(),
                contato.getDataCadastro()
        );
    }
}
