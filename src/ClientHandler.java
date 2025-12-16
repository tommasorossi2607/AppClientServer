import java.io.*;
import java.net.Socket;

public class ClientHandler Implements Runnable {
private Socket socket;
public ClientHandler(Socket socket){
    this.socket = socket;
}
@Override
    public void run(){
    try{
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), );
    }{
        String inputLine;
        while ((inputLine = in.readLine()) != null){
            if ("BYE".equalsIgnoreCase(inputLine));
            System.out.println(inputLine);
            String response = inputLine.toUpperCase();
            System.out.println("ECHO: "+ response);
        }
    }catch(IOException e){
        e.printStrackTrace();
    }finally{
        try{socket.close(); } catch(IOException e) {System.out.println(e.toString());
    }
}
}

