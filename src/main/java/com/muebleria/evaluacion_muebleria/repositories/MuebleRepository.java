package com.muebleria.evaluacion_muebleria.repositories;

import com.muebleria.evaluacion_muebleria.models.Mueble;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MuebleRepository extends JpaRepository<Mueble, Long> {
    List<Mueble> findByEstado(String estado);
}