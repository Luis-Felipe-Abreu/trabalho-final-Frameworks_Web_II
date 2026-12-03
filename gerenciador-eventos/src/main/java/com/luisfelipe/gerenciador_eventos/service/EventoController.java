package com.luisfelipe.gerenciador_eventos.service;

import com.luisfelipe.gerenciador_eventos.model.Evento;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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