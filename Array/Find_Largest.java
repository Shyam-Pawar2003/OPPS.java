package Array;

import java.util.Scanner;

public class Find_Largest {
    public static int Largest(int marks[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i < marks.length; i++){
            if(largest < marks[i]){
                largest = marks[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int marks[] = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }
        int largestValue = Largest(marks); // Store the returned value from the method.
        System.out.println("Largest value is " + largestValue);
        sc.close();
    }
}
