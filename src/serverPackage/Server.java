package serverPackage;

import java.io.*;
import java.net.*;
import opretionPackage.*;

public class Server {
    public static void main(String[] args) {
        int port = 5000;
        System.out.println("Serveur en attente de connexion sur le port " + port + "...");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            Socket socket = serverSocket.accept();
            System.out.println("Client connecté : " + socket.getInetAddress());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            Operation op = (Operation) in.readObject();
            System.out.println("Reçu : " + op.getOperande1() + " " + op.getOperateur() + " " + op.getOperande2());
            double resultat = 0;
            boolean erreur = false;
            switch (op.getOperateur()) {
                case "+":
                    resultat = op.getOperande1() + op.getOperande2();
                    break;
                case "-":
                    resultat = op.getOperande1() - op.getOperande2();
                    break;
                case "*":
                    resultat = op.getOperande1() * op.getOperande2();
                    break;
                case "/":
                    if (op.getOperande2() != 0)
                        resultat = op.getOperande1() / op.getOperande2();
                    else
                        erreur = true;
                    break;
                default:
                    erreur = true;
                    break;
            }
            if (erreur)
                out.writeObject("Erreur : opération impossible.");
            else
                out.writeObject("Résultat = " + resultat);

            System.out.println("Résultat envoyé au client.");
            socket.close();
            System.out.println("Connexion fermée.");

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
