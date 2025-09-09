import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Сlient {
    public static void main(String[] args) {
        String serverIp = "localhost";
        int serverPort = 8089;

        try (Socket socket = new Socket(serverIp, serverPort)) {
            System.out.println("Установленно подключение");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out =
                    new PrintWriter(socket.getOutputStream(), true);

            String greeting=in.readLine();
            System.out.println(" Сервер  "+greeting);

            String name = " Студент Нетологии ";

            String messageToServer = "Привет, Я "+name;
            out.println(messageToServer);
            System.out.println("Отправили " + messageToServer);

            String response = in.readLine();
            System.out.println("Сервер:" + response);


        } catch (Exception e) {
            System.err.println("Ошибка подключения " + e.getMessage());
        }
    }
}
