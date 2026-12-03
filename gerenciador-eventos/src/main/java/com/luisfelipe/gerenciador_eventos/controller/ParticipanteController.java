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

import com.luisfelipe.gerenciador_eventos.model.Participante;

@RestController
@RequestMapping("/api/Participantes")
@CrossOrigin(origins = "*") // libera o React pra consumir
public class ParticipanteController {

    private final ParticipanteService service;

    public ParticipanteController() {
        this.service = new ParticipanteService();
    }

    private static class ParticipanteService {
        private final java.util.Map<Long, Participante> participantes = new java.util.LinkedHashMap<>();
        private long proximoId = 1;

        public java.util.List<Participante> listar() {
            return new java.util.ArrayList<>(participantes.values());
        }

        public Participante buscarPorId(Long id) {
            Participante participante = participantes.get(id);
            if (participante == null) {
                throw new RuntimeException("Participante não encontrado: " + id);
            }
            return participante;
        }

        public Participante criar(Participante participante) {
            participante.setId(proximoId++);
            participantes.put(participante.getId(), participante);
            return participante;
        }

        public Participante atualizar(Long id, Participante participante) {
            buscarPorId(id);
            participante.setId(id);
            participantes.put(id, participante);
            return participante;
        }

        public void deletar(Long id) {
            if (participantes.remove(id) == null) {
                throw new RuntimeException("Participante não encontrado: " + id);
            }
        }
    }

    @GetMapping
    public List<Participante> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Participante buscar(@PathVariable Long id) { return service.buscarPorId(id); }

    @PostMapping
    public Participante criar(@RequestBody Participante participante) { return service.criar(participante); }

    @PutMapping("/{id}")
    public Participante atualizar(@PathVariable Long id, @RequestBody Participante e) {
        return service.atualizar(id, e);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { service.deletar(id); }
};