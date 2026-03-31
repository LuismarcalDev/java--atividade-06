package com.luis.catalogo.repository;

import com.luis.catalogo.model.Contato;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato, Long> {

    List<Contato> findByNomeContainingIgnoreCase(String nome);

    Optional<Contato> findByEmail(String email);
}
