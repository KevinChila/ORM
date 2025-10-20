/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad.logica;

import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author kchil
 */


@Entity
public class Carro implements Serializable {
    
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id ;
    @Basic
    private String nombre;
    private String marca;
    
    @Temporal(TemporalType.DATE)
    private Date facha;

    public Carro() {
    }

    public Carro( String nombre, String marca, Date facha) {
        
        this.nombre = nombre;
        this.marca = marca;
        this.facha = facha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Date getFacha() {
        return facha;
    }

    public void setFacha(Date facha) {
        this.facha = facha;
    }

    @Override
    public String toString() {
        return "Carro{" + "id=" + id + ", nombre=" + nombre + ", marca=" + marca + ", facha=" + facha + '}';
    }
    
    
    
}
