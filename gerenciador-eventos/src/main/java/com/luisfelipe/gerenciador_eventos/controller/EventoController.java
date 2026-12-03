package com.luisfelipe.gerenciador_eventos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luisfelipe.gerenciador_eventos.model.Evento;
import com.luisfelipe.gerenciador_eventos.service.EventoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // libera o React pra consumir
public class EventoController {

    private final EventoService service;

    @GetMapping
    public List<Evento> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Evento buscar(@PathVariable Long id) { return service.buscarPorId(id); }

    @PostMapping
    public Evento criar(@RequestBody Evento evento) { return service.criar(evento); }

    @PutMapping("/{id}")
    public Evento atualizar(@PathVariable Long id, @RequestBody Evento e) {
        return service.atualizar(id, e);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { service.deletar(id); }
};