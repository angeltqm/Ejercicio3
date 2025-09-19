//Nieblas Hollman Mia Anangel 00000267653
//Esta es la clase main y es solo para mostrar que las demas clases
//se ejecutan de manera correcta

package com.mycompany.bolsagen_00000267653;
import java.util.Scanner;
import implementaciones.BolsaGen;
import excepciones.BolsaException;
import implementaciones.BolsaGenNum;
public class BolsaGen_00000267653 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        BolsaGen<String> bolsa = new BolsaGen<>(5);
        
        try{
            bolsa.agrega("Manzana");
            bolsa.agrega("Pera");
            bolsa.agrega("Platano");
            bolsa.agrega("Carne");
            
            System.out.println("Contenido de la bolsa: "+bolsa);
            System.out.println("\nNumero de objetos: "+bolsa.obtenNumObjetos());
            System.out.println("\nContiene 'pera'? "+bolsa.contiene("Pera"));
            System.out.println("\nCuantas 'manzana'? "+bolsa.cuenta("Manzana"));
            System.out.println("\nEliminando un objeto aleatorio: "+bolsa.remueve());
            System.out.println("\nEliminando 'pera': "+bolsa.remueve("Pera"));
            System.out.println("\nContenido de la bolsa: "+bolsa);
            
            bolsa.limpia();
            System.out.println("\nBolsa despues de limpiar: "+bolsa);
        } catch (BolsaException e){
            System.out.println("\nError: "+e.getMessage());
        }
        
        System.out.println("\nPrueba de BolsaGenNum: ");
        BolsaGenNum<Double> bolsaNum = new BolsaGenNum<>(5);
        
        try{
            bolsaNum.agrega(2.5);
            bolsaNum.agrega(4.0);
            bolsaNum.agrega(6.5);
            bolsaNum.agrega(1.0);
            
            System.out.println("\nContenido de la bolsa numerica: "+bolsaNum);
            System.out.println("\nSuma: "+bolsaNum.suma());
            System.out.println("\nPromedio: "+bolsaNum.promedio());
            System.out.println("\nNumero de elementos mayores al promedio: "+bolsaNum.mayores());
        } catch (BolsaException e){
            System.out.println("Error: "+e.getMessage());
        }
        scanner.close();
    }
}
