import java.io.*;

public class FileCopy {
    public static void main(String[] args) {
        try {
          
            FileInputStream source = new FileInputStream("source.txt");
            FileOutputStream destination = new FileOutputStream("destination.txt");

            int data;

          
            while ((data = source.read()) != -1) {
                destination.write(data);
            }

          
            source.close();
            destination.close();

            System.out.println("File copied successfully! from source.txt to destination.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
