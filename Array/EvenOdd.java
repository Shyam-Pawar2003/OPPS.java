package Array;

import java.awt.*;
import java.util.Scanner;

public class EvenOdd {
    public static void check(int[] Numbers){
        System.out.println("Classification of even or odd:");
        for(int i = 0; i<Numbers.length; i++){
            if (Numbers[i] % 2 == 0){
                System.out.println(Numbers[i] + " is Even");
            } else {
                System.out.println(Numbers[i] + " is Odd");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Element");
        int n = sc.nextInt();
        int [] Numbers = new int[n];
        System.out.println("Enter "+ n + " Number ");
        for (int i =0; i < n; i++) {
            Numbers[i] = sc.nextInt();
        }
        check(Numbers);
    }
}
