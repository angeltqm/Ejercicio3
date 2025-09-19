//Nieblas Hollman Mia Anangel 00000267653
//Esta clase es la version generica del ejercicio bolsa de la
//asignacion 2

package implementaciones;


import excepciones.BolsaException;
import java.util.Random;

public class BolsaGen<T> {
    private int tamBolsa;
    private int numObjetos;
    private T[] objetos;
    
    public BolsaGen(int tamBolsa){
        if (tamBolsa < 0){
            throw new BolsaException("El tamaño de la bolsa no puede ser negativo");
        }
        this.tamBolsa = tamBolsa;
        this.numObjetos = 0;
        this.objetos = (T[]) new Object[tamBolsa];
    }
     public int obtenNumObjetos(){
         return numObjetos;
     }
     
     public boolean vacia(){
         return numObjetos == 0;
     }
     
     public void agrega(T objeto){
         if(numObjetos>= tamBolsa){
             throw new BolsaException("La bolsa esta llena");
         }
         objetos[numObjetos++]=objeto;
     }
     
     public T remueve(){
         if (vacia()){
             throw new BolsaException("La bolsa esta vacia");
         }
         Random rand = new Random();
         int index = rand.nextInt(numObjetos);
         T eliminado = objetos[index];
         for (int i = index; i <numObjetos - 1; i++){
             objetos[i] = objetos[i + 1];
         }
         objetos[--numObjetos] = null;
         return eliminado;
     }
     
     public T remueve(T objeto){
         if (vacia()){
             throw new BolsaException("La bolsa esta vacia");
         }
         for (int i = 0; i < numObjetos; i++){
             if (objetos[i].equals(objeto)){
                 T eliminado = objetos[i];
                 for (int j = i; j <numObjetos - 1;j++){
                     objetos[j]=objetos[j+1];
                 }
                 objetos[--numObjetos]=null;
                 return eliminado;
             }
         }
         return null;
     }
     
     public void limpia(){
         for(int i = 0; i < numObjetos; i++){
             objetos[i] = null;
         }
         numObjetos = 0;
     }
     
     public int cuenta(T objeto){
         int contador = 0;
         for(int i = 0; i<numObjetos;i++){
             if (objetos[i].equals(objeto)){
                 contador++;
             }
         }
         return contador;
     }
     
     public boolean contiene(T objeto){
         for (int i = 0; i <numObjetos; i++){
             if (objetos[i].equals(objeto)){
                 return true;
             }
         }
         return false;
     }
     
     public Object[] obtenObjetos(){
         Object[] copia = new Object[numObjetos];
         for (int i = 0; i < numObjetos; i++){
             copia [i] = objetos[i];
         }
         return copia;
     }

    @Override
    public String toString() {
        if (numObjetos==0)return"[]";
        StringBuilder sb=new StringBuilder("[");
        for (int i = 0; i <numObjetos; i++){
            sb.append(objetos[i]);
            if (i<numObjetos-1) sb.append(", ");
        }
        sb.append("]"); 
        return sb.toString();
    }
    
}
