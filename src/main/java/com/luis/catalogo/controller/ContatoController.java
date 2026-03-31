package com.luis.catalogo.controller;

import com.luis.catalogo.dto.ContatoRequest;
import com.luis.catalogo.dto.ContatoResponse;
import com.luis.catalogo.service.ContatoService;
import java.util.List;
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

@RestController
@RequestMapping("/api/contatos")
public class ContatoController {

    private final ContatoService contatoService;

    public ContatoController(ContatoService contatoService) {
        this.contatoService = contatoService;
    }

    @GetMapping
    public List<ContatoResponse> listarTodos() {
        return contatoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ContatoResponse buscarPorId(@PathVariable Long id) {
        return contatoService.buscarPorId(id);
    }

    @GetMapping("/pesquisa")
    public List<ContatoResponse> pesquisarPorNome(@RequestParam String nome) {
        return contatoService.pesquisarPorNome(nome);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContatoResponse criar(@RequestBody ContatoRequest request) {
        return contatoService.criar(request);
    }

    @PutMapping("/{id}")
    public ContatoResponse atualizar(@PathVariable Long id, @RequestBody ContatoRequest request) {
        return contatoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        contatoService.deletar(id);
    }
}
