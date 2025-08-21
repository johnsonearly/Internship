import java.io.*;
import java.net.*;
public  class Client {
    private  Socket socket;
    private DataInputStream inputStream = null;
    private BufferedReader console = null;
    private DataOutputStream outputStream = null;
    private String name;
    public Client(String address, int port){
        try {

            socket = new Socket(address,port);
            console = new BufferedReader(new InputStreamReader(System.in));
            outputStream = new DataOutputStream(socket.getOutputStream());
            inputStream = new DataInputStream(socket.getInputStream());
            System.out.println("Welcome to this mini chat app application");
            System.out.println("The whole point is to create a mini chat application using multi- socket programming");
            System.out.println("What name would you like to be referred to as");
            name = console.readLine();
            outputStream.writeUTF(socket.getInetAddress() + " == " + name);

            new Thread(() -> {
                try{
                    String serverMsg;
                    while(!(serverMsg = inputStream.readUTF()).equals("End")){
                        System.out.println("/n" + serverMsg);
                        System.out.println(name);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }).start();
            String message = "";
            while(!message.equalsIgnoreCase("End")){
                System.out.println(name + ":");
                message = console.readLine();
                outputStream.writeUTF(message);
            }
            socket.close();
            console.close();
            outputStream.close();
            inputStream.close();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static void main(String [] args){
        Client client = new Client("127.0.0.1", 5000);

    }

}
