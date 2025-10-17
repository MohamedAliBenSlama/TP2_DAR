package serverPackage;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 5000;
        System.out.println("Serveur en attente de connexion sur le port " + port + "...");

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            Socket socket = serverSocket.accept();
            System.out.println("Client connecté : " + socket.getInetAddress());


            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

           
            String operande1 = in.readLine();
            String operateur = in.readLine();
            String operande2 = in.readLine();

            System.out.println("Reçu : " + operande1 + " " + operateur + " " + operande2);

       
            double resultat = 0;
            try {
                double a = Double.parseDouble(operande1);
                double b = Double.parseDouble(operande2);

                switch (operateur) {
                    case "+": resultat = a + b; break;
                    case "-": resultat = a - b; break;
                    case "*": resultat = a * b; break;
                    case "/":
                        if (b != 0) resultat = a / b;
                        else {
                            out.println("Erreur");
                            socket.close();
                            return;
                        }
                        break;
                    default:
                        out.println("Erreur");
                        socket.close();
                        return;
                }

                out.println("Resultat = " + resultat);
                System.out.println("Resultat envoyé au client.");

            } catch (NumberFormatException e) {
                out.println("Erreur");
            }

            socket.close();
            System.out.println("Connexion fermée.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
