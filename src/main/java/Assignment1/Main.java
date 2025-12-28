package Assignment1;
import java.util.Scanner;
public class Main {
    private static Object Emploer;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Is male (true/false): ");
        boolean isMale = scanner.nextBoolean();
        Human human1 = new Student(age, name, isMale, "AITU", 3.5f
        );
        
        IStudy studyRef = new Student(19, "Dana", false, "KBTU", 3.9f
        );

        // 🔹 reference = class itself
        Employee employee = new Employee(30, "Azamat", true, "Developer", 400000f
        );
        human1.introduce();
        System.out.println(human1.getRole());
        studyRef.study();
        System.out.println(studyRef.getStudyHours());
        employee.introduce();
        employee.Work();
        employee.study();
        System.out.println(employee.getSalary());
        System.out.println(Employee.company);

        Student student = new Student(20, "Ayazhan", false, "AITU", 3.5f
        );

        student.showGpa();
        student.setGpa(3.8f);
        System.out.println("Updated GPA: " + student.getGpa());
    }
}
