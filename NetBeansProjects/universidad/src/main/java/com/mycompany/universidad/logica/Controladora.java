/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad.logica;

import com.mycompany.universidad.persistencia.ControladoraPersistencia;
import java.util.ArrayList;

/**
 *
 * @author kchil
 */
public class Controladora {
    
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public void crearCarro(Carro car){
        
        controlPersis.crearCarro(car);
        
        
    }
 
    public void eliminarCarro(int id){
        
         controlPersis.eliminarCarro(id);
        
    }
    
    public void editarCarro (Carro car){
        
         controlPersis.editarCarro(car);
         
        
    }
    
    public Carro traerCarro(int id){
      
        return controlPersis.traerCarro(id);
    }
    
    public ArrayList<Carro> traerListaCarro(){
        
        return controlPersis.traerListaCarro();
        
    }
}
