package com.sena.adso.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name="prestamo")
public class PrestamoModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name="id_empleado",nullable = false)
    private EmpleadoModel empleado;
    
     @ManyToOne
    @JoinColumn(name="id_tipo",nullable = false)
    private TipoPrestamoModel tipoPrestamo;
     
     private Double monto;
     private Integer plazo_meses;
     private Double tasa;
     private Double cuota_mensual;
     private Boolean descuento_nomina;
     private String estado;
     private LocalDate fechaSolicitud;

    public PrestamoModel() {
    }

    public PrestamoModel(Integer id, EmpleadoModel empleado, TipoPrestamoModel tipoPrestamo, Double monto, Integer plazo_meses, Double tasa, Double cuota_mensual, Boolean descuento_nomina, String estado, LocalDate fechaSolicitud) {
        this.id = id;
        this.empleado = empleado;
        this.tipoPrestamo = tipoPrestamo;
        this.monto = monto;
        this.plazo_meses = plazo_meses;
        this.tasa = tasa;
        this.cuota_mensual = cuota_mensual;
        this.descuento_nomina = descuento_nomina;
        this.estado = estado;
        this.fechaSolicitud = fechaSolicitud;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public EmpleadoModel getEmpleado() {
        return empleado;
    }

    public void setEmpleado(EmpleadoModel empleado) {
        this.empleado = empleado;
    }

    public TipoPrestamoModel getTipoPrestamo() {
        return tipoPrestamo;
    }

    public void setTipoPrestamo(TipoPrestamoModel tipoPrestamo) {
        this.tipoPrestamo = tipoPrestamo;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public Integer getPlazo_meses() {
        return plazo_meses;
    }

    public void setPlazo_meses(Integer plazo_meses) {
        this.plazo_meses = plazo_meses;
    }

    public Double getTasa() {
        return tasa;
    }

    public void setTasa(Double tasa) {
        this.tasa = tasa;
    }

    public Double getCuota_mensual() {
        return cuota_mensual;
    }

    public void setCuota_mensual(Double cuota_mensual) {
        this.cuota_mensual = cuota_mensual;
    }

    public Boolean getDescuento_nomina() {
        return descuento_nomina;
    }

    public void setDescuento_nomina(Boolean descuento_nomina) {
        this.descuento_nomina = descuento_nomina;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    @Override
    public String toString() {
        return "PrestamoModel{" + "id=" + id + ", empleado=" + empleado + ", tipoPrestamo=" + tipoPrestamo + ", monto=" + monto + ", plazo_meses=" + plazo_meses + ", tasa=" + tasa + ", cuota_mensual=" + cuota_mensual + ", descuento_nomina=" + descuento_nomina + ", estado=" + estado + ", fechaSolicitud=" + fechaSolicitud + '}';
    }
    
}
