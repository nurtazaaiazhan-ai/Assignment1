package Assignment1;

public class Emploer extends Human {

    private String position;
    private float salary;
    public static String company = "JetBrains";

    public Emploer(int age, String name, boolean isMale) {
        super(age, name, isMale);
    }

    public Emploer(int age, String name, boolean isMale, String position, float salary) {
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
        public float getSalary() {
            return salary;
        }
        public void setSalary(float salary) {
            this.salary = salary;
        }

}
