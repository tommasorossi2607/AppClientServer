import java.net.Socket;
import java.io.*;
public class ClientSemplice {
    public static void main(String[] args){
        final String hostname= "127.0.0.1";
        final int port = 12345;
        try (Socket socket = new Socket(hostname, port)){
       PrintWriter out= new PrintWriter(socket.getOutputStream());
       BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
       Scanner scanner = new Scanner(System.in);
       System.out.println("Dalla porta: " + socket.getLocalPort()  + " - Sulla porta: " + socket.getPort() + " - Connesso al server. Scrivi qualcosa:");
       String userInput;
       while(userInput = scanner.nextLine()) != null) {
    System.out.println(userInput);
    System.out.println("Risposta: " + in.readLine());
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
