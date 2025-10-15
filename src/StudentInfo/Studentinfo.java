package StudentInfo;
import java.util.Scanner;

public class Studentinfo 
{
    public static void main(String[] args) 
    {

        Scanner input = new Scanner(System.in);

        System.out.println("How many students do you want to enter?");
        int numberOfStudents = input.nextInt();
        input.nextLine(); 
        for (int i = 1; i <= numberOfStudents; i++) {
            System.out.println("\nEnter details for student " + i + ":");

            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.print("Enter age: ");
            int age = input.nextInt();

            System.out.print("Enter grade: ");
            char grade = input.next().charAt(0);
            input.nextLine();

            System.out.println("\n--- Student " + i + " Information ---");
            System.out.println("Name  : " + name);
            System.out.println("Age   : " + age);
            System.out.println("Grade : " + grade);
            System.out.println("--------------*--------------");
        }

        input.close();
    }
}
