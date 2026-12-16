package org.example.sumnjivenarudzbe.repository;

import org.example.sumnjivenarudzbe.model.Prodavnica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdavnicaRepository extends JpaRepository<Prodavnica, Long> {

    boolean existsByEmail(String email);
    Optional<Prodavnica> findByEmail(String email);
}
