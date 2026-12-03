package com.luisfelipe.gerenciador_eventos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.luisfelipe.gerenciador_eventos.model.Evento;
import com.luisfelipe.gerenciador_eventos.repository.EventoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository repository;

    public List<Evento> listar() {
        return repository.findAll();
    }

    public Evento buscarPorId(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    public Evento criar(Evento evento) {
        return repository.save(evento);
    }

    public Evento atualizar(Long id, Evento dados) {
        Evento e = buscarPorId(id);
        e.setNome(dados.getNome());
        e.setDescricao(dados.getDescricao());
        e.setData(dados.getData());
        e.setLocal(dados.getLocal());
        e.setCapacidade(dados.getCapacidade());
        return repository.save(e);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
};