import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;

public class CLIENTE {

    public static void main(String[] args) {
        InetSocketAddress dir = new InetSocketAddress("localhost", 6666);

        try (
                Socket socket = new Socket();
        ) {
            socket.connect(dir);
            System.out.println("Conectado al servidor en puerto 6666.");
            System.out.println("Escribe 'adios' para terminar la conversación.");

            // enviar datos al Servidor
            PrintWriter escritorServidor = new PrintWriter(socket.getOutputStream(), true);

            // leer la respuesta del Servidor
            BufferedReader lectorServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // leer la entrada del teclado del usuario
            BufferedReader lectorTeclado = new BufferedReader(new InputStreamReader(System.in));

            String lineaTeclado;
            String respuestaServidor;

            while (true) {
                System.out.print("Tú: ");
                lineaTeclado = lectorTeclado.readLine();

                if (lineaTeclado == null) {
                    break;
                }

                // Enviar la línea al Servidor
                escritorServidor.println(lineaTeclado);

                if (lineaTeclado.equalsIgnoreCase("adios")) {
                    System.out.println("Cerrando conexión...");
                    break;
                }

                // Leer y mostrar la respuesta del servidor
                respuestaServidor = lectorServidor.readLine();
                if (respuestaServidor != null) {
                    System.out.println(respuestaServidor);
                } else {
                    System.out.println("El servidor ha cerrado la conexión.");
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Error en el cliente: " + e.getMessage());
            // e.printStackTrace();
        }
        System.out.println("Cliente terminado.");
    }
}