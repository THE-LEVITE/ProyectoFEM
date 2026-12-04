package com.sena.adso.service;

import com.sena.adso.model.DescuentoNominaModel;
import com.sena.adso.model.AfiliacionModel;
import com.sena.adso.repository.AfiliacionRepository;
import com.sena.adso.repository.DescuentoNominaRepository;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DescuentoNominaService {

    @Autowired
    private AfiliacionRepository AfiliacionRepo;

    @Autowired
    private DescuentoNominaRepository DescuentoRepo;

    public DescuentoNominaModel registrarAporte(Integer empleadoId, Double monto, String periodo) {

        AfiliacionModel afiliacion = AfiliacionRepo.findByEmpleadoId(empleadoId);

        if (afiliacion == null) {
            throw new IllegalArgumentException("El empleado no tiene una afiliación registrada");
        }

        if (afiliacion.getActiva() == null || !afiliacion.getActiva()) {
            throw new IllegalArgumentException("La afiliacion esta Inactiva");
        }

        if (DescuentoRepo.existsByEmpleadoIdAndConceptoAndPeriodo(empleadoId, "aporte", periodo)) {
            throw new IllegalArgumentException("El aporte para el periodo " + periodo + " ya fue registrado.");
        }

        if (monto == null || monto <= 0) {
            throw new IllegalArgumentException("El monto del aporte debe de ser mayor a cero");
        }

        DescuentoNominaModel descuento = new DescuentoNominaModel();

        descuento.setId_empleado(afiliacion.getEmpleado());
        descuento.setPeriodo(periodo);
        descuento.setConcepto("aporte");
        descuento.setMonto(monto);
        descuento.setGenerado_el(LocalDateTime.now());
        
        Double saldoActual = afiliacion.getSaldoAhorro() != null ? afiliacion.getSaldoAhorro() : 0.0;
        afiliacion.setSaldoAhorro(saldoActual + monto);
        
        AfiliacionRepo.save(afiliacion);
        return DescuentoRepo.save(descuento);
    }
}