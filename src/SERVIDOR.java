import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class SERVIDOR {
    public static void main(String[] args) {

        InetSocketAddress dir = new InetSocketAddress("localhost", 6666);

        try (
                ServerSocket servidor = new ServerSocket();
        ) {
            servidor.bind(dir);
            System.out.println("SERVIDOR esperando conexiones en puerto 6666...");

            // espera y acepta la conexión del cliente
            try (Socket socket = servidor.accept()) {
                System.out.println("Cliente conectado.");

                // enviar datos al Cliente
                PrintWriter escritorCliente = new PrintWriter(socket.getOutputStream(), true);

                // leer datos del Cliente
                BufferedReader lectorCliente = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                String lineaCliente;

                // Bucle de lectura y respuesta continua
                while (true) {
                    // Lee la línea del cliente
                    lineaCliente = lectorCliente.readLine();

                    if (lineaCliente == null) {
                        System.out.println("Cliente ha cerrado la conexión (null recibido).");
                        break;
                    }
                    if (lineaCliente.equalsIgnoreCase("adios")) {
                        System.out.println("Recibido 'adios'. Terminando conversación.");
                        break;
                    }

                    System.out.println("Cliente dice: " + lineaCliente);

                    // envía la misma línea de vuelta al cliente, prefijada con "ECO:"
                    String respuestaEco = "ECO: " + lineaCliente;
                    escritorCliente.println(respuestaEco);
                    System.out.println("Servidor responde: " + respuestaEco);
                }

            } catch (IOException e) {
                System.err.println("Error de comunicación con el cliente: " + e.getMessage());
            } finally {
                System.out.println("Conexión con el cliente cerrada.");
            }
        } catch (IOException e) {
            System.err.println("Error al iniciar el servidor: " + e.getMessage());
        }
        System.out.println("Servidor terminado.");
    }
}