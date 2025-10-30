package Bank;

import static org.junit.Assert.*;
import org.junit.Test;

public class CuentaTest {

    @Test
    public void testIngreso() {
        Cuenta c = new Cuenta("12345", "CR7", 0);
        c.ingresar(100);
        assertEquals(100, c.getSaldo(), 0.001);
    }

    @Test
    public void testRetiro() {
        Cuenta c = new Cuenta("12345", "CR7", 200);
        c.retirar(50);
        assertEquals(150, c.getSaldo(), 0.001);
    }

    @Test
    public void testFondosInsuficientes() {
        Cuenta c = new Cuenta("12345", "CR7", 0);
        c.retirar(600);
        assertEquals(0, c.getSaldo(), 0.001); // Should not go below -500
    }
    
    @Test
    public void testEscenarioCompleto() {
        // Create two accounts
        Cuenta c1 = new Cuenta("12345", "Cliente1", 50);
        Cuenta c2 = new Cuenta("67890", "Cliente2", 0);

        // Step 3: withdraw 200 from c1
        c1.retirar(200);
        // Step 4: withdraw 350 from c2
        c2.retirar(350);
        // Step 5: deposit 100 into c1
        c1.ingresar(100);
        // Step 6: withdraw 200 from c1
        c1.retirar(200);
        // Step 7: withdraw 150 from c2
        c2.retirar(150);
        // Step 8: deposit 50 into c2
        c2.ingresar(50);
        // Step 9: withdraw 100 from c2
        c2.retirar(100);

        // Final checks
        assertEquals(-250, c1.getSaldo(), 0.001); // c1 final balance
        assertEquals(-450, c2.getSaldo(), 0.001); // c2 final balance
    }

}
