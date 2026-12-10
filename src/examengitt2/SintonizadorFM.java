/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examengitt2;

/**
 *
 * @author andre
 */
public class SintonizadorFM {

     // atributos de la clase sintonizador;
	double frecuencia;  

	// constructores  
   SintonizadorFM(){  // constructores  
        frecuencia=80;
    }
    SintonizadorFM( double frecuencia){
        this.frecuencia=frecuencia;
    }
    
    double up(){

       if (frecuencia == 108){
           frecuencia = 80;
       }else{ frecuencia = frecuencia + 0.5;}
        return(frecuencia);
    }

    double down(){
    if (frecuencia == 80){
        frecuencia = 108;
    }else{ frecuencia = frecuencia - 0.5;}
    return(frecuencia);
    }
    void display(){
        System.out.println(" SINTONIZANDO LA FRECUENCIA "+ frecuencia +" MHz");
    }
    
}
