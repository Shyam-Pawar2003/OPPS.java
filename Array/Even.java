package Array;

import java.util.Scanner;

public class Even {
    public static void enven( int [] numbers){
        System.out.println("Even numbers are:");
        for (int i = 0; i<numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.println(numbers[i]);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Element");
        int n = sc.nextInt();

        int [] numbers = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0 ; i < numbers.length; i++){
            numbers[i] = sc.nextInt();
        }
        // call the method
        enven(numbers);


    }
}
