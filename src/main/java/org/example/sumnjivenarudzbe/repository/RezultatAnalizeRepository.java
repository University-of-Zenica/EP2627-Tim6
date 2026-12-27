package org.example.sumnjivenarudzbe.repository;

import org.example.sumnjivenarudzbe.model.RezultatAnalize;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RezultatAnalizeRepository extends JpaRepository<RezultatAnalize, Long> {
    Optional<RezultatAnalize> findByNarudzba_NarudzbaId(String narudzbaId);
}
