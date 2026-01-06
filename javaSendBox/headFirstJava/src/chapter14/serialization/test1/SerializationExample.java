package chapter14.serialization.test1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SerializationExample implements Serializable {

    public static final String fileName = "MySerializationExample.dick";

    public static void main(String[] args) {
        /*Box boxToSerialize1 = new Box(1);
        boxToSerialize1.setHeight(20);
        boxToSerialize1.setWidth(50);
        Box boxToSerialize2 = new Box(2);
        boxToSerialize2.setHeight(30);
        boxToSerialize2.setWidth(40);

        System.out.println(boxToSerialize1);
        System.out.println(boxToSerialize2);
        System.out.println();

        SerializationExample.serialize(boxToSerialize1, boxToSerialize2);*/
        List<Box> deserializedBoxes = SerializationExample.deserialize(2);

        System.out.println(deserializedBoxes.get(0));
        System.out.println(deserializedBoxes.get(1));
    }

    public static void serialize(Object... objects) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileName);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            for (Object object: objects) {
                objectOutputStream.writeObject(object);
            }
            objectOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> deserialize(int initCapacity) {
        List<T> objects = new ArrayList<>(initCapacity);
        ObjectInputStream objectInputStream = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(fileName);
            objectInputStream = new ObjectInputStream(fileInputStream);
            while (true) {
                objects.add((T)objectInputStream.readObject());
            }
        } catch (EOFException e) {
            try {
                objectInputStream.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            return objects;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return objects;
    }

}
