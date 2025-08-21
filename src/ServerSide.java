import java.net.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServerSide {
    private Socket socket = null;
    private ServerSocket serverSocket = null;
    private DataInputStream inputStream = null;
    private static final List<ClientHandler> clients = Collections.synchronizedList(new ArrayList<>());

    public ServerSide(int port){
        try{
            serverSocket = new ServerSocket(port);
            System.out.println("Server has started. Waiting for any client");
            while(true) {
                socket = serverSocket.accept();
                System.out.println("Client connected" + socket.getInetAddress());
                ClientHandler clientHandler = new ClientHandler(socket);
                clients.add(clientHandler);
                clientHandler.start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
    public static void main(String[] args){
        ServerSide serverSide = new ServerSide(5000);
    }
    class ClientHandler extends Thread{
        private Socket clientSocket;
        private DataInputStream inputStream1;
        private  DataOutputStream dataOutputStream;

        public ClientHandler(Socket clientSocket){
            this.clientSocket = clientSocket;
        }
        public void run(){
            try{
               inputStream1 = new DataInputStream(new BufferedInputStream(clientSocket.getInputStream()));
               dataOutputStream = new DataOutputStream( clientSocket.getOutputStream());
               String inputLine;
               while(!(inputLine = inputStream1.readUTF()) .equals("End")){
                   System.out.println("Client " + clientSocket.getInetAddress() + ": " + inputLine);
                   broadcast("[" + clientSocket.getInetAddress() + "] " + inputLine,this);

               }

            } catch (IOException e) {
                System.out.println("Client disconnected: " +clientSocket.getInetAddress());
            }



        }

        private  void broadcast(String message, ClientHandler sender){
            synchronized (clients){
                for (ClientHandler client: clients){
                    if(client!=sender){
                        try{
                            client.dataOutputStream.writeUTF(message);

                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
    }

}
