//Nieblas Hollman Mia Anangel 00000267653
//Esta es la clase que utilizan las demas para generar las excepciones

package excepciones;
import java.lang.RuntimeException;

public class BolsaException extends RuntimeException{

     public BolsaException() {
        super();
    }

    public BolsaException(String s) {
        super(s);
    }
}
