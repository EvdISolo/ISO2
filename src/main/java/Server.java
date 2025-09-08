import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8090;
        System.out.println("Север запущен на порту " + port);
        System.out.println("Сервер запущен");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    String clientIP = clientSocket.getInetAddress().getHostAddress();

                    int clientPort = clientSocket.getPort();
                    System.out.println("Новое подключение ");
                    System.out.println("IP клиента " + clientIP);
                    System.out.println("Порт клиента " + clientPort);
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(clientSocket.getInputStream())
                    );
                    PrintWriter out = new PrintWriter(
                            clientSocket.getOutputStream(), true
                    );
                    out.println("Приветствую тебя");

                    String message = in.readLine();
                    System.out.println("Получено сообщение " + message);
                    String response = String.format("Привет %s Твой порт: %d", message, clientPort);
                    out.println(response);
                    System.out.println("Отправлен ответ");
                    System.out.println("--------");
                } catch (Exception e) {
                    System.out.println("Ошибка при работе с клиентом" + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Не удалось запустить сервер " + e.getMessage());
        }
    }
}
