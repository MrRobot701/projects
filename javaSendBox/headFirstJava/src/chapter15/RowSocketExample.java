package chapter15;

import java.io.*;
import java.net.Socket;

public class RowSocketExample {
    public static void main(String[] args) {

    }

    public void read() {
        try {
            Socket socket = new Socket("127.0.0.1", 4242);
            InputStreamReader inputStreamReader = new InputStreamReader(socket.getInputStream());
            BufferedReader reader = new BufferedReader(inputStreamReader);
            String message = reader.readLine();
            System.out.println(message);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void write() {
        try {
            Socket socket = new Socket("127.0.0.1", 5000);
            PrintWriter pw = new PrintWriter(socket.getOutputStream());
            pw.write("Holly shit");
            pw.println("Don't get it");
            BufferedWriter writer = new BufferedWriter(pw);
            writer.write("Hello");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
