package entidades;

import java.util.ArrayList;
import java.util.List;

public class Modelo {
    private String cedula;
    private String correo;
    private String telefono;
    private String nombre;
    private boolean preferencial;
    private final ArrayList<Modelo> usuarios = new ArrayList<>();
    private final Tarjeta tarjeta = new Tarjeta();

    public Modelo() {
        tarjeta.asignarTarjeta(this);
    }

    public void setDatos(String cedula, String correo, String telefono, String nombre, boolean preferencial) {
        this.cedula = cedula;
        this.correo = correo;
        this.telefono = telefono;
        this.nombre = nombre;
        this.preferencial = preferencial;
    }

    public void agregarUsuarios(String cedula, String correo, String telefono, String nombre, boolean preferencial){
        Modelo usuario = new Modelo();
        usuario.setDatos(cedula, correo, telefono, nombre, preferencial);
        usuarios.add(usuario);
    }

    public List<Modelo> getUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public String getResumen() {
        return "Cedula: " + cedula + ", Correo: " + correo + ", Telefono: " + telefono + ", Nombre: " + nombre + ", Preferencial: " + preferencial;
    }

    public void cargarSaldoTarjeta(double saldo) {
        tarjeta.cargarSaldo(saldo);
    }

    public boolean pagarPasajeTarjeta() {
        return tarjeta.pagarPasaje();
    }

    public double tarjeta() {
        return tarjeta.getSaldo();
    }
}