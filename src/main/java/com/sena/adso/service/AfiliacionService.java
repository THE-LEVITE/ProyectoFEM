package com.sena.adso.service;

import com.sena.adso.model.AfiliacionModel;
import com.sena.adso.model.EmpleadoModel;
import com.sena.adso.repository.AfiliacionRepository;
import com.sena.adso.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AfiliacionService {

    @Autowired
    private AfiliacionRepository AfiRepo;
    private EmpleadoRepository empleRepo;

    public Iterable<AfiliacionModel> ListarAfiliaciones() {
        return AfiRepo.findByActivaTrue();
    }

    public AfiliacionModel crearAfiliacion(AfiliacionModel Afiliacion) {

        return AfiRepo.save(Afiliacion);
    }

    public AfiliacionModel actualizarAfiliacion(AfiliacionModel afiliEdit, Integer id) {

        AfiliacionModel afiliExis = AfiRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe una afilicacion con el ID: " + id));

        afiliExis.setEmpleado(afiliEdit.getEmpleado());
        afiliExis.setAporteMensual(afiliEdit.getAporteMensual());
        afiliExis.setFechaAfiliacion(afiliEdit.getFechaAfiliacion());
        afiliExis.setSaldoAhorro(afiliEdit.getSaldoAhorro());
        afiliExis.setActiva(afiliEdit.getActiva());

        return AfiRepo.save(afiliExis);

    }

    public AfiliacionModel inactivarAfiliacion(Integer id) {

        AfiliacionModel afiliExis = AfiRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe una afilicacion con el ID: " + id));

        if (!afiliExis.getActiva()) {
            throw new IllegalArgumentException("Error el empleado ingresado ya esta inactivo");
        }

        afiliExis.setActiva(Boolean.FALSE);

        return AfiRepo.save(afiliExis);

    }
    
    public AfiliacionModel actualizarSaldoAhorro(AfiliacionModel afiliacion, Integer id){
        
        AfiliacionModel afiliExis = AfiRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe una afilicacion con el ID: " + id));

        if (!afiliExis.getActiva()) {
            throw new IllegalArgumentException("Error el empleado ingresado ya esta inactivo");
        }
        
        Integer idEmpleado = afiliExis.getEmpleado();
        
        EmpleadoModel empleado = empleRepo.findById(idEmpleado)
                .orElseThrow(() -> new IllegalArgumentException("No existe una afilicacion con el ID: " + id));
        
        Double salarioFinal = empleado.getSalario() - afiliExis.getAporteMensual();
        
        afiliExis.setSaldoAhorro(salarioFinal);
        
        return AfiRepo.save(afiliExis);
        
    }
}
