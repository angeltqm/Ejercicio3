// Nieblas Hollman Mia Anangel
// En esta clase hacen los tests de BolsaGen para asegurarnos
// que de excepcion al tratar de hacer un metodo con valores vacios
package implementaciones;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import excepciones.BolsaException;

public class BolsaGenTest {
    
    @Test
    public void testConstructorNegativo(){
        assertThrows(BolsaException.class, ()->{
            new BolsaGen<String>(-1);
        });
    }
    
    @Test
    public void testAgregaYObtenNumObjetos(){
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        bolsa.agrega("B");
        assertEquals(2, bolsa.obtenNumObjetos());
    }
    
    @Test
    public void testAgregaEnBolsaLlena(){
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agrega("X");
        bolsa.agrega("Y");
        assertThrows(BolsaException.class, ()->{
            bolsa.agrega("Z");
        });
    }
    
    @Test
    public void testRemueveAleatorio(){
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        bolsa.agrega("B");
        bolsa.agrega("C");
        String eliminado = bolsa.remueve();
        assertNotNull(eliminado);
        assertEquals(2, bolsa.obtenNumObjetos());
    }
    
    @Test
    public void testRemueveDeBolsaVacia() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        assertThrows(BolsaException.class, () -> {
            bolsa.remueve();
        });
    }
    
    @Test
    public void testRemuevePorObjetoExistente() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        bolsa.agrega("B");
        String eliminado = bolsa.remueve("A");
        assertEquals("A", eliminado);
        assertEquals(1, bolsa.obtenNumObjetos());
    }
    
    @Test
    public void testRemuevePorObjetoNoExistente() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        bolsa.agrega("B");
        assertNull(bolsa.remueve("Z"));
    }
    
    @Test
    public void testCuentaYContiene() {
        BolsaGen<String> bolsa = new BolsaGen<>(5);
        bolsa.agrega("A");
        bolsa.agrega("B");
        bolsa.agrega("A");
        assertEquals(2, bolsa.cuenta("A"));
        assertTrue(bolsa.contiene("B"));
        assertFalse(bolsa.contiene("Z"));
    }
    
    @Test
    public void testLimpia() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("X");
        bolsa.agrega("Y");
        bolsa.limpia();
        assertTrue(bolsa.vacia());
        assertEquals(0, bolsa.obtenNumObjetos());
    }

    @Test
    public void testObtenObjetos() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        bolsa.agrega("B");
        Object[] objs = bolsa.obtenObjetos();
        assertEquals(2, objs.length);
    }

    @Test
    public void testToString() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agrega("A");
        bolsa.agrega("B");
        String esperado = "[A, B]";
        assertEquals(esperado, bolsa.toString());
    }
    
    public BolsaGenTest() {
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
