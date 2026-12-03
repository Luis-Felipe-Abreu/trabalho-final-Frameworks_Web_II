package com.luisfelipe.gerenciador_eventos.repository;

import com.luisfelipe.gerenciador_eventos.model.Participante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {
}
