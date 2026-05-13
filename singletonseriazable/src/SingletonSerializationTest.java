import java.io.*;

public class SingletonSerializationTest {
    public static void main(String[] args) {
        try {
            Singleton instance1 = Singleton.getInstance();

            // Serialize object to file
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("singleton.ser"));
            out.writeObject(instance1);
            out.close();

            // Deserialize object from file
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("singleton.ser"));
            Singleton instance2 = (Singleton) in.readObject();
            in.close();

            System.out.println("Czy instancje sa rowne? " + (instance1 == instance2));
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
