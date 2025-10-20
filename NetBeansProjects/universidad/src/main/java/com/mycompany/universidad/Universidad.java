/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.universidad;

import com.mycompany.universidad.logica.Carro;
import com.mycompany.universidad.logica.Controladora;
import java.util.ArrayList;
import java.util.Date;



/**
 *
 * @author kchil
 */
public class Universidad {

    public static void main(String[] args) {
        
       Controladora control = new Controladora();
      
       // Ingresar  datos
       
       Carro carr = new Carro("Pik", "Kia", new Date());
       
       Carro car1 = new Carro("mazda", "chevy ", new Date());
       
       Carro car2 = new Carro("Sportage", "Kia", new Date());
        
       control.crearCarro(carr);
        control.crearCarro(car1);
        control.crearCarro(car2);
       
       // editar
       
        car1.setNombre("Tahoe");
        
         control.editarCarro(car1);
        

     // eliminar 
        
       control.eliminarCarro(2);
        
        
      // mostrar base 
      
      Carro aut = control.traerCarro(2);
      //buscar individual  
      
      System.out.println(" el carro es "+ aut.toString());
      
      // buscar todo
      
      System.out.println(" ******************* ");
      
      
      ArrayList<Carro> listaCarro = control.traerListaCarro();
      
      
      for(Carro ca : listaCarro){
          
          System.out.println("el alumno es " + ca.toString());
          
      }
      
      System.out.println(" ******************* ");
    }
}
