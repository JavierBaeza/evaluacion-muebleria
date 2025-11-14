package com.muebleria.evaluacion_muebleria.repositories;

import com.muebleria.evaluacion_muebleria.models.Variante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VarianteRepository extends JpaRepository<Variante, Long> {
}