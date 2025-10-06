public class TeachingAssistant extends Student {
    private String assignedCourse;

    public TeachingAssistant(int id, String name, int age, String program, int year, double gpa, String assignedCourse) {
        super(id, name, age, program, year, gpa);
        this.assignedCourse = assignedCourse;
    }

    // MUST be public to correctly override abstract method
    @Override
    public void introduce() {
        System.out.println("Hi, I'm TA " + name + " for " + assignedCourse + " course. GPA: " + super.gpa);
    }

    @Override
    public String evaluatePerformance() {
        if(super.gpa >= 3.5) return "Excellent TA";
        else return "Average TA";
    }

    @Override
    public String toString() {
        return super.toString() + ", Assigned Course: " + assignedCourse;
    }
}
