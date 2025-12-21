package Assignment1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Is male (true/false): ");
        boolean isMale = scanner.nextBoolean();

        Human human = new Human(age, name, isMale);
        Emploer employer = new Emploer(30, "Azamat", true);
        Student student = new Student(20, "Ayazhan", false, "AITU", 3.5f);
        human.introduce();
        System.out.println(human.getRole());

        employer.introduce();
        System.out.println(employer.getRole());
        System.out.println(Emploer.company);

        student.introduce();
        System.out.println(student.getRole());
        student.setGpa(3.8f);
        System.out.println("Updated GPA: " + student.getGpa());
    }
}
