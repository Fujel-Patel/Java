import java.util.Scanner;

public class percentage_calculator {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter total out of marks");
    int totalMarks = sc.nextInt();

    System.out.println("marks of subject 1");
    float marks1 = sc.nextFloat();
    
    System.out.println("marks of subject 2");
    float marks2 = sc.nextFloat();

    System.out.println("marks of subject 3");
    float marks3 = sc.nextFloat();

    System.out.println("marks of subject 4");
    float marks4 = sc.nextFloat();

    System.out.println("marks of subject 5");
    float marks5 = sc.nextFloat();

    float totalMarksObatained = marks1 + marks2 + marks3 + marks4 + marks5;
    float percentages = (totalMarksObatained/(5*totalMarks))*100;
    System.out.println("The percentage of student is ="+percentages+"%");

    sc.close();
}
}
