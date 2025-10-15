import java.util.Scanner;
public class StudentInfo {

	 public static void main(String[] args) 
	 {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter student name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter student age: ");
	        int age = sc.nextInt();

	        System.out.print("Enter student grade: ");
	        char grade = sc.next().charAt(0);
	        System.out.println("\n===== Student Details =====");
	        System.out.printf("Name  : %s%n", name);
	        System.out.printf("Age   : %d%n", age);
	        System.out.printf("Grade : %c%n", grade);
	        System.out.println("============================");

	        sc.close();
	    }

}
