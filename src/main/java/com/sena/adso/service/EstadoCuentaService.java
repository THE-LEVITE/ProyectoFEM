package com.sena.adso.service;

import com.sena.adso.model.AfiliacionModel;
import com.sena.adso.model.PrestamoModel;
import com.sena.adso.repository.AfiliacionRepository;
import com.sena.adso.repository.PrestamoRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EstadoCuentaService {

    @Autowired
    private AfiliacionRepository afiliacionRepo;

    @Autowired
    private PrestamoRepository prestamoRepo;

    public Map<String, Object> consultarEstadoCuenta(Integer idEmpleado) {

        AfiliacionModel afiliacion = afiliacionRepo.findByEmpleadoId(idEmpleado);

        List<String> estadosVigentes = List.of("aprobado", "en_pago");

        List<PrestamoModel> prestamoVigentes = prestamoRepo.findByEmpleadoIdAndEstadoIn(idEmpleado, estadosVigentes);

        Map<String, Object> respuestas = new HashMap<>();

        Map<String, Object> datosAfiliado = new HashMap<>();
        datosAfiliado.put("id", afiliacion.getEmpleado().getId());
        datosAfiliado.put("nombres", afiliacion.getEmpleado().getNombres());
        datosAfiliado.put("apellidos", afiliacion.getEmpleado().getApellidos());
        datosAfiliado.put("documento", afiliacion.getEmpleado().getDocumento());

        respuestas.put("afiliado", datosAfiliado);
        respuestas.put("saldoAhorro", afiliacion.getSaldoAhorro());
        respuestas.put("aporteMensual", afiliacion.getAporteMensual());
        respuestas.put("prestamoVigentes", prestamoVigentes);
        
        return respuestas;

    }

}
