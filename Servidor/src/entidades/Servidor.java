package entidades;

import java.net.*;
import java.io.*;

public class Servidor {

    public void iniciar(int puerto) throws Exception {

        ServerSocket server = new ServerSocket(puerto);
        System.out.println("Servidor corriendo en puerto " + puerto);

        while (true) {

            Socket socket = server.accept();
            System.out.println("Cliente conectado");

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true);

            String mensaje = entrada.readLine();
            System.out.println("Peticion del cliente: " + mensaje);

            salida.println("Peticion recivida: " + mensaje);

            socket.close();
        }
    }
}