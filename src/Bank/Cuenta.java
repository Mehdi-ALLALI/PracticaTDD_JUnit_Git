package Bank;

import java.util.ArrayList;
import java.util.List;

public class Cuenta {
	public String mNumero;
    public String mTitular;
    public double mSaldo;
    public List<Movimiento> mMovimientos;

    public Cuenta(String numero, String titular, double saldoInicial) {
        this.mNumero = numero;
        this.mTitular = titular;
        this.mSaldo = saldoInicial;
        this.mMovimientos = new ArrayList<>();
    }

    public void ingresar(double x) {
        Movimiento m = new Movimiento(x, 'D', "Ingreso");
        mMovimientos.add(m);
        mSaldo += x;
    }

    public void retirar(double x) {
        if (mSaldo - x < -500) {
            System.out.println("Fondos insuficientes para retirar " + x + "€");
        } else {
            Movimiento m = new Movimiento(x, 'H', "Reintegro");
            mMovimientos.add(m);
            mSaldo -= x;
        }
    }

    public double getSaldo() {
        return mSaldo;
    }

}
