/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sena.adso.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tipo_prestamo")
public class TipoPrestamoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_tipo")
    private Integer id;
    
    private String nombre;
    private Double montoMax;
    private Double tasa;

    public TipoPrestamoModel() {
    }

    public TipoPrestamoModel(Integer id, String nombre, Double montoMax, Double tasa) {
        this.id = id;
        this.nombre = nombre;
        this.montoMax = montoMax;
        this.tasa = tasa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getMontoMax() {
        return montoMax;
    }

    public void setMontoMax(Double montoMax) {
        this.montoMax = montoMax;
    }

    public Double getTasa() {
        return tasa;
    }

    public void setTasa(Double tasa) {
        this.tasa = tasa;
    }

    @Override
    public String toString() {
        return "TipoPrestamoModel{" + "id=" + id + ", nombre=" + nombre + ", montoMax=" + montoMax + ", tasa=" + tasa + '}';
    }
    
}
