package entidades;

public class Tarjeta {
    private Modelo usuario;
    private double saldo;
    private static final double VALOR_PASAJE = 1.0;

    public void asignarTarjeta(Modelo usuario) {
        this.usuario = usuario;
    }

    public void cargarSaldo(double saldo) {
        if (saldo > 0) {
            this.saldo += saldo;
        }
    }

    public boolean pagarPasaje() {
        if (usuario == null) {
            return false;
        }

        if (saldo >= VALOR_PASAJE) {
            saldo -= VALOR_PASAJE;
            return true;
        }

        return false;
    }

    public double getSaldo() {
        return saldo;
    }
}

