//Nieblas Hollman Mia Anangel 00000267653
//Esta clase tiene los metodos suma, promedio y mayores 

package implementaciones;
import excepciones.BolsaException;

public class BolsaGenNum<T extends Number> extends BolsaGen<T>{
    public BolsaGenNum(int tamBolsa){
        super(tamBolsa);
    }
    
    public double suma(){
        if (vacia()){
            throw new BolsaException("La bolsa esta vacia, no se puede calcular");
        }
        double total = 0.0;
        for (Object obj : this.obtenObjetos()){
            total += ((Number) obj).doubleValue();
        }
        return total;
    }
    
    public double promedio(){
        if (vacia()){
            throw new BolsaException("La bolsa esta vacia, no se puede calcular el promedio");
        }
        return suma()/obtenNumObjetos();
    }
    
    public int mayores(){
        if (vacia()){
            throw new BolsaException("La bolsa esta vacia, no se pueden mostrar los elementos mayores al promedio");
        }
        double prom = promedio();
        int contador = 0;
        for (Object obj:this.obtenObjetos()){
            if (((Number) obj).doubleValue()>prom){
                contador++;
            }
        }
        return contador;
    }
}
