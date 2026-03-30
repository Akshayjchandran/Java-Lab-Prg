import java.io.*;
import java.util.Scanner;

public class FileWriteRead {
    public static void main(String[] args) {
        try {
            
            FileWriter writer = new FileWriter("sample.txt");
            Scanner sc = new Scanner(System.in);

         
            System.out.println("Enter some text to write into the file:");
            String data = sc.nextLine();

          
            writer.write(data);
            writer.close();

          
            FileReader reader = new FileReader("sample.txt");
            BufferedReader br = new BufferedReader(reader);

           
            System.out.println("\nContents of the file:");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

           
            br.close();
            sc.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
