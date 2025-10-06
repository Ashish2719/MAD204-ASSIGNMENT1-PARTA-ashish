public class Student extends Person implements Evaluable {
    protected String program;
    protected int year;
    protected double gpa;

    public Student(int id, String name, int age, String program, int year, double gpa) {
        super(id, name, age);
        this.program = program;
        this.year = year;
        this.gpa = gpa;
    }

    @Override
    public void introduce() {
        System.out.println("Hi, I'm " + name + ", a " + year + " year student in " + program + ".");
    }

    @Override
    public String evaluatePerformance() {
        if (gpa >= 3.5) return "Excellent Student";
        else if (gpa >= 2.5) return "Good Student";
        else return "Needs Improvement";
    }

    @Override
    public String toString() {
        return super.toString() + ", Program: " + program + ", Year: " + year + ", GPA: " + gpa;
    }
}
