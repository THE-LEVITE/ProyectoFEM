package com.sena.adso.repository;

import com.sena.adso.model.DescuentoNominaModel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DescuentoNominaRepository extends JpaRepository<DescuentoNominaModel, Integer>{
    
    List<DescuentoNominaModel> findByEmpleadoIdAndPeriodo(Integer id_empleado, String periodo);
    
    boolean existsByEmpleadoIdAndConceptoAndPeriodo(Integer id_empleado, String concepto, String periodo);
    
}
