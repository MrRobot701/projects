package chapter14.serialization.test2;

import java.io.*;
import java.util.Arrays;

public class GameSaverTest {

    private static final String FILE = "./serializedData/GameCharacters.ser";

    public static void main(String[] args) {
        GameCharacter[] characters = new GameCharacter[3];
        characters[0] = new GameCharacter(50, "Elf", new String[] {"bow", "sword", "dust"});
        characters[1] = new GameCharacter(200, "Troll", new String[] {"bare hands", "big ax"});
        characters[2] = new GameCharacter(120, "Magician", new String[] {"spells", "invisibility"});


        try {
            ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream(FILE));
            os.writeObject(characters[0]);
            os.writeObject(characters[1]);
            os.writeObject(characters[2]);
        } catch (IOException e) {
            e.printStackTrace();
        }
        characters = new GameCharacter[3];

        try {
            ObjectInputStream is = new ObjectInputStream(new FileInputStream(FILE));
            characters[0] = (GameCharacter) is.readObject();
            characters[1] = (GameCharacter) is.readObject();
            characters[2] = (GameCharacter) is.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        Arrays.asList(characters).forEach(System.out::println);
    }
}
