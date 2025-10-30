package Bank;

import java.util.ArrayList;
import java.util.List;

public class Cuenta {
    private String numero;
    private String titular;
    private double saldo;
    private List<Movimiento> movimientos;

    public Cuenta(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.movimientos = new ArrayList<>();
    }

    public void ingresar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede ingresar una cantidad negativa o nula.");
            return;
        }
        Movimiento m = new Movimiento(cantidad, 'D', "Ingreso");
        movimientos.add(m);
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede retirar una cantidad negativa o nula.");
            return;
        }
        if (saldo - cantidad < -500) {
            System.out.println("Fondos insuficientes para retirar " + cantidad + "€");
        } else {
            Movimiento m = new Movimiento(cantidad, 'H', "Reintegro");
            movimientos.add(m);
            saldo -= cantidad;
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
