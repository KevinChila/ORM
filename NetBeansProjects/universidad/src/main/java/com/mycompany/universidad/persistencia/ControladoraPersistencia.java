/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad.persistencia;

import com.mycompany.universidad.logica.Carro;
import com.mycompany.universidad.persistencia.exceptions.NonexistentEntityException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kchil
 */
public class ControladoraPersistencia {
    
    CarroJpaController carJpa = new  CarroJpaController();

    public void crearCarro(Carro car) {
        carJpa.create(car);

         
    }

    public void eliminarCarro(int id) {
      
        try {
            carJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }

    public void editarCarro(Carro car) {
        
        try {
            carJpa.edit(car);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }

    public Carro traerCarro(int id) {
        
       return carJpa.findCarro(id);
    }

    public ArrayList<Carro> traerListaCarro() {
        
        List<Carro> listita = carJpa.findCarroEntities();
        
        ArrayList<Carro> listaCarro = new ArrayList<Carro> (listita);
       
        return listaCarro;
        
        
        
    }
    
    
}
