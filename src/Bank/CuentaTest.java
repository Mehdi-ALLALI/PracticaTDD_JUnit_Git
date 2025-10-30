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
}
