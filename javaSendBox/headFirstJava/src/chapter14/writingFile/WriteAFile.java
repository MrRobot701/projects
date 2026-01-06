package chapter14.writingFile;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteAFile {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("./serializedData/Foo.txt");
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            bufferedWriter.write("Fuck you bitch!");
            bufferedWriter.newLine();
            bufferedWriter.write("Fuck you little cuck!");
            bufferedWriter.newLine();
            bufferedWriter.write("Fuck you little shit!");
            bufferedWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
