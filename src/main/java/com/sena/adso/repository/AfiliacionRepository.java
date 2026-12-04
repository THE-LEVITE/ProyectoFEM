package com.sena.adso.repository;

import com.sena.adso.model.AfiliacionModel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AfiliacionRepository extends JpaRepository<AfiliacionModel, Integer> {

        List<AfiliacionModel> findByActivaTrue();
        
        AfiliacionModel findByEmpleadoId(Integer id);

}
