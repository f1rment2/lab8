import java.io.*;
import java.net.*;

public class TcpClient {
    public static void sendCommand(String ip, int port, String command) {
        try (Socket socket = new Socket(ip, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            out.println(command);
        } catch (IOException e) {
            System.err.println("[TCP Client] Ошибка отправки команды: " + e.getMessage());
        }
    }
}