// Nieblas Hollman Mia Anangel
//En esta clase se hacen los tests de la clase BolsaGenNum para asegurar
// que no haya valores vacios

package implementaciones;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import excepciones.BolsaException;

public class BolsaGenNumTest {
    
    @Test
    public void testSumaCorrecta(){
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        bolsa.agrega(2.0);
        bolsa.agrega(3.5);
        bolsa.agrega(4.5);
        assertEquals(10.0, bolsa.suma(), 0.0001);
    }
    
    @Test
    public void testSumaVacia(){
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(3);
        assertThrows(BolsaException.class, ()->{
            bolsa.suma();
        });
    }
    
    @Test
    public void testPromedioCorrecto(){
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(4);
        bolsa.agrega(2.0);
        bolsa.agrega(4.0);
        bolsa.agrega(6.0);
        assertEquals(4.0, bolsa.promedio(), 0.0001);
    }
    
    @Test
    public void testPromedioVacio(){
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(2);
        assertThrows(BolsaException.class, ()->{
            bolsa.promedio();
        });
    }
    
    @Test
    public void testMayoresCorrecto(){
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        bolsa.agrega(2.0);
        bolsa.agrega(4.0);
        bolsa.agrega(6.0);
        bolsa.agrega(8.0);
        assertEquals(2, bolsa.mayores());
    }
    
    @Test
    public void testMayoresVacio(){
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(3);
        assertThrows(BolsaException.class, ()->{
            bolsa.mayores();
        });
    }
    
    public BolsaGenNumTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
}
