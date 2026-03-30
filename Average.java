import java.util.Scanner;
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
 }
}
public class Average {
    public static int checkPositive(int num) throws NegativeNumberException {
       if (num < 0) {
         throw new NegativeNumberException("Negative numbers are not allowed : " + num);
        }
        return num;  }
 public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   int n;
   double sum = 0;
   int count = 0;
   System.out.print("Enter number of integers: ");
   n = sc.nextInt();
    for (int i = 0; i < n; i++) {
      try {
           System.out.print("Enter number: ");
             int num = sc.nextInt();
             sum += checkPositive(num); 
             count++;
            } catch (NegativeNumberException e) {
                System.out.println("Exception: " + e.getMessage());   }
        }
        if (count > 0) {
            double avg = sum / count;
            System.out.println("Average of positive numbers = " + avg);
        } else {
            System.out.println("No valid positive numbers entered.");
        }

        sc.close();
    }
}
