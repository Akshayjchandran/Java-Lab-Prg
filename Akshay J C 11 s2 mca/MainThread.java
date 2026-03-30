
import java.util.Scanner;

class MultiplicationTable extends Thread {
    public void run() {
        System.out.println("\nMultiplication Table of 5:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }
    }
}

class PrimeNumbers extends Thread {
    int n;

    PrimeNumbers(int n) {
        this.n = n;
    }

public void run() {
        System.out.println("\nFirst " + n + " Prime Numbers:");
        int count = 0, num = 2;

        while (count < n) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                count++;
            }
            num++;
     }
       System.out.println();
    }

 boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
 return true;
 }
}
public class MainThread {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter the value of N (number of primes): ");
     int n = sc.nextInt();
     MultiplicationTable t1 = new MultiplicationTable();
     PrimeNumbers t2 = new PrimeNumbers(n);
     t1.start();
     t2.start();
     sc.close();
    }
}

