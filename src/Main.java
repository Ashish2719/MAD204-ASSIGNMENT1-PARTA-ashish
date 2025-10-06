public class Professor extends Person implements Evaluable {
    private String department;
    private String title;

    public Professor(int id, String name, int age, String department, String title) {
        super(id, name, age);
        this.department = department;
        this.title = title;
    }

    @Override
    public void introduce() {
        System.out.println("Hello, I'm Prof. " + name + " from " + department + " (" + title + ").");
    }

    @Override
    public String evaluatePerformance() {
        return "Professor " + name + " has performed well in teaching responsibilities.";
    }

    @Override
    public String toString() {
        return super.toString() + ", Department: " + department + ", Title: " + title;
    }
}
