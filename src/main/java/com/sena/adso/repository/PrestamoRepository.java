package com.sena.adso.repository;

import com.sena.adso.model.PrestamoModel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrestamoRepository extends JpaRepository<PrestamoModel, Integer>{
    
    List<PrestamoModel> findByEmpleadoIdAndEstadoIn(Integer idEmpleado, List<String> estados);
    
}
