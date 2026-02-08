// import java.util.Scanner;

// class student {
//     int id;
//     String name;
//     Scanner sc;

//     public void studen(){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter your id = ");
//         id = sc.nextInt();
        
//         sc.nextLine();

//         System.out.print("enter your name = ");
//         name = sc.nextLine();
//     }

//    public void closeScanner(){
//         sc.close();
//    }

//    public void display(){
//         System.out.println("Student name id :" + id);
//         System.out.println("Student name is :" + name);
//    }

// }

// public class first {
//        public static void main(String[] args) {
//         student s = new student();
//         s.studen();
//         s.display();
//         s.closeScanner();
//     }
// }

import java.util.Scanner;

class Student {
    int id;
    String name;
    Scanner sc;

    public Student() {
        sc = new Scanner(System.in);
        System.out.print("Enter your ID: ");
        id = sc.nextInt();  // Read integer input for ID
        
        sc.nextLine();  // Consume the newline left-over
        
        System.out.print("Enter your name: ");
        name = sc.nextLine();  // Read the next full line of text
    }

    public void closeScanner() {
        sc.close();  // Close the scanner
    }

    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student name is: " + name);
    }
}

public class First {
    public static void main(String[] args) {
        Student s = new Student();  // Constructing a Student object
        s.display();  // Display student details
        s.closeScanner();  // It's important to close the scanner when done using it
    }
}
