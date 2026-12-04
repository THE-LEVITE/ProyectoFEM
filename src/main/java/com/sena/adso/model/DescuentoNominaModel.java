package com.sena.adso.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "descuento_nomina")
public class DescuentoNominaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name="id_empleado", nullable = false)
    private EmpleadoModel empleado;
    private String periodo;
    private String concepto;
    private Double monto;
    private Integer id_prestamo;
    private LocalDateTime generado_el;

    public DescuentoNominaModel() {
    }

    public DescuentoNominaModel(Integer id, EmpleadoModel empleado, String periodo, String concepto, Double monto, Integer id_prestamo, LocalDateTime generado_el) {
        this.id = id;
        this.empleado = empleado;
        this.periodo = periodo;
        this.concepto = concepto;
        this.monto = monto;
        this.id_prestamo = id_prestamo;
        this.generado_el = generado_el;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public EmpleadoModel getId_empleado() {
        return empleado;
    }

    public void setId_empleado(EmpleadoModel empleado) {
        this.empleado = empleado;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public Integer getId_prestamo() {
        return id_prestamo;
    }

    public void setId_prestamo(Integer id_prestamo) {
        this.id_prestamo = id_prestamo;
    }

    public LocalDateTime getGenerado_el() {
        return generado_el;
    }

    public void setGenerado_el(LocalDateTime generado_el) {
        this.generado_el = generado_el;
    }

    @Override
    public String toString() {
        return "DescuentoNominaModel{" + "id=" + id + ", id_empleado=" + empleado + ", periodo=" + periodo + ", concepto=" + concepto + ", monto=" + monto + ", id_prestamo=" + id_prestamo + ", generado_el=" + generado_el + '}';
    }

}
