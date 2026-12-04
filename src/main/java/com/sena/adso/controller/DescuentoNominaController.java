package com.sena.adso.controller;

import com.sena.adso.model.DescuentoNominaModel;
import com.sena.adso.service.DescuentoNominaService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/aportes")
public class DescuentoNominaController {

    @Autowired
    private DescuentoNominaService descuentoSer;

    @PostMapping("registrar/{id}")
    public ResponseEntity<?> registrarAporte(@PathVariable Integer id,
            @RequestBody Map<String, Object> body) {

        try {
            
            Double monto = Double.valueOf(body.get("monto").toString());
            String periodo = body.get("periodo").toString();
            DescuentoNominaModel descuento = descuentoSer.registrarAporte(id, monto, periodo);
            return ResponseEntity.ok("Aporte registrado correctamente. Concepto: " + descuento.getConcepto());
        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest().body(e.getMessage());

        }

    }

}
