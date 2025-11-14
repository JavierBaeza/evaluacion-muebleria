package com.muebleria.evaluacion_muebleria.services;

import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.repositories.MuebleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MuebleService {

    private final MuebleRepository muebleRepository;

    @Autowired
    public MuebleService(MuebleRepository muebleRepository) {
        this.muebleRepository = muebleRepository;
    }

    public List<Mueble> listarMuebles() {
        return muebleRepository.findAll();
    }

    public Mueble guardarMueble(Mueble mueble) {
        // Si no viene estado, por defecto es "activo"
        if (mueble.getEstado() == null) {
            mueble.setEstado("activo");
        }
        return muebleRepository.save(mueble);
    }

    public Optional<Mueble> obtenerPorId(Long id) {
        return muebleRepository.findById(id);
    }

    public Mueble actualizarMueble(Long id, Mueble muebleDetalles) {
        Mueble mueble = muebleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mueble no encontrado con id: " + id));

        mueble.setNombre(muebleDetalles.getNombre());
        mueble.setTipo(muebleDetalles.getTipo());
        mueble.setPrecioBase(muebleDetalles.getPrecioBase());
        mueble.setStock(muebleDetalles.getStock());
        mueble.setTamano(muebleDetalles.getTamano());
        mueble.setMaterial(muebleDetalles.getMaterial());
    
        return muebleRepository.save(mueble);
    }

    public void desactivarMueble(Long id) {
        Mueble mueble = muebleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mueble no encontrado con id: " + id));
        
        mueble.setEstado("inactivo");
        muebleRepository.save(mueble);
    }
}