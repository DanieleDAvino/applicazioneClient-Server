import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteSemplice {
    public static void main(String[] args) throws IOException {
        final String hostName = "127.0.0.1";
        final int port =12345;
        try(Socket socket = new Socket(hostName, port)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in);
            System.out.println("Dalla porta: " + socket.getLocalPort()
                    + " - Sulla porta: " + socket.getPort()
                    + " Connesso al server. Scrivi qualcosa:");
            String userInput;
            while ((userInput = scanner.nextLine()) != null) {
                out.println(userInput);
                System.out.println("Risposta: " + in.readLine());
            }
        }catch(IOException e){
            e.printStackTrace();
        }


    }
}