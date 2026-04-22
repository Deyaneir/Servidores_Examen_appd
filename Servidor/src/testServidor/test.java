package testServidor;
import entidades.Servidor;
public class test {
    public static void main(String[] args) throws Exception {
        Servidor servidor = new Servidor();
        servidor.iniciar(5000);
    }
}