package Assignment1;

public final class Student extends Human implements IStudy {
    private String university;
    private float gpa;
    public final int MAX_GPA = 4;
    public Student(int age, String name, boolean isMale,
                   String university, float gpa) {
        super(age, name, isMale);
        this.university = university;
        this.gpa = gpa;
    }
    public String getUniversity() {return university;
    }
    public void setUniversity(String university) {
        this.university = university;
    }
    public float getGpa() {return gpa;
    }
    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    @Override
    public void study() {
        System.out.println(name + " studies at " + university);
    }
    @Override
    public int getStudyHours() {
        return 6;
    }
    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public void Work() {

    }

    public final void showGpa() {
        System.out.println("GPA: " + gpa);
    }
}
