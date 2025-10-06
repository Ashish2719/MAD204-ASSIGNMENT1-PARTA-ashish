import java.io.Serializable;

public abstract class Person implements Serializable {
    protected int id;
    protected String name;
    protected int age;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public abstract void introduce();

    public void celebrateBirthday() {
        this.age += 1;
        System.out.println(name + " is now " + age + " years old!");
    }

    public abstract String evaluatePerformance();

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
