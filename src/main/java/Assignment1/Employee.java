package Assignment1;

public class Employee extends Human implements IWork, IStudy {

    private String position;
    private float salary;
    public static String company = "JetBrains";

    public Employee(int age, String name, boolean isMale) {
        super(age, name, isMale);
    }

    @Override
    public String getRole() {
        return "";
    }

    @Override
    public void Work() {

    }

    public Employee(int age, String name, boolean isMale, String position, float salary) {
        super(age, name, isMale);
        this.position = position;
        this.salary = salary;
    }
        public String getPosition() {
            return position;
        }
        public void setPosition(String position) {
            this.position = position;
        }
        public void setSalary(float salary) {
            this.salary = salary;
        }

    @Override
    public void work() {
        System.out.println(name + " is working as " + position);
    }

    @Override
    public float getSalary() {
        return salary;
    }


    @Override
    public void study() {

    }

    @Override
    public int getStudyHours() {
        return 0;
    }
}
