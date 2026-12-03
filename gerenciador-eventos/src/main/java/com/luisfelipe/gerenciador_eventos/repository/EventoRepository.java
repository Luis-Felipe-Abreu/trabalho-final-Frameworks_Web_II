package com.luisfelipe.gerenciador_eventos.repository;
import com.luisfelipe.gerenciador_eventos.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}