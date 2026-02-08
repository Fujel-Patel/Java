// package com.company;
import java.util.Scanner;

public class input {

    public static void main(String[] args) {
        System.out.println("Taking input from the user");
        Scanner f = new Scanner(System.in);

        // System.out.println("enter a number 1");
        // int a = f.nextInt();
        // System.out.println("enter a number 2");
        // int b = f.nextInt();
        // int c = a + b;
        // System.out.println("sum of number 1 and number 2 is :");
        // System.out.println(c);

        // boolean b1 = f.hasNextInt();
        // System.out.println(b1);

        // String str = f.next();
        String str1 = f.nextLine();
        System.out.println(str1);
        f.close();
    }
}
