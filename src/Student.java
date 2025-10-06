public class Student extends Person implements Evaluable {
    private String program;
    private int year;
    double gpa;

    // Constructor overloading
    public Student(int id, String name, int age, String program, int year, double gpa) {
        super(id, name, age);
        this.program = program;
        this.year = year;
        this.gpa = gpa;
    }

    public Student(int id, String name, int age) {
        super(id, name, age);
        this.program = "Unknown";
        this.year = 1;
        this.gpa = 0.0;
    }

    @Override
    public void introduce() {
        System.out.println("Hi, I'm " + name + ", a student in " + program + ", Year " + year + " with GPA: " + gpa);
    }

    @Override
    public String evaluatePerformance() {
        if(gpa >= 3.7) return "A";
        else if(gpa >= 3.0) return "B";
        else if(gpa >= 2.0) return "C";
        else return "D";
    }

    @Override
    public String toString() {
        return super.toString() + ", Program: " + program + ", Year: " + year + ", GPA: " + gpa;
    }
}
