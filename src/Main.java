
import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    static ArrayList<Person> people = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();
        int choice = 0;
        do {
            System.out.println("\n=== People Management System ===");
            System.out.println("1. Add Person");
            System.out.println("2. List People");
            System.out.println("3. Search Person by ID");
            System.out.println("4. Search Person by Name");
            System.out.println("5. Remove Person");
            System.out.println("6. Celebrate Birthday");
            System.out.println("7. Show Performance Evaluation");
            System.out.println("8. Run Countdown (Recursion Demo)");
            System.out.println("9. Save & Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch(Exception e) {
                System.out.println("Invalid input, please enter a number.");
                continue;
            }

            switch(choice) {
                case 1: addPerson(); break;
                case 2: listPeople(); break;
                case 3: searchById(); break;
                case 4: searchByName(); break;
                case 5: removePerson(); break;
                case 6: celebrateBirthday(); break;
                case 7: showPerformance(); break;
                case 8: countdownMenu(); break;
                case 9: saveToFile(); break;
                default: System.out.println("Invalid selection.");
            }

        } while(choice != 9);
    }

//    method of menu style ...

    public static void addPerson() {
        System.out.println("Choose type: 1. Student 2. Professor 3. Teaching Assistant");
        try {
            int type = Integer.parseInt(sc.nextLine());
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());
            if(age <= 0) throw new InputMismatchException("Age must be positive.");

            switch(type) {
                case 1: // for student
                    System.out.print("Enter Program: ");
                    String program = sc.nextLine();
                    System.out.print("Enter Year: ");
                    int year = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter GPA (0-4): ");
                    double gpa = Double.parseDouble(sc.nextLine());
                    if(gpa < 0 || gpa > 4) throw new InputMismatchException("GPA must be 0-4.");
                    people.add(new Student(id, name, age, program, year, gpa));
                    break;
                case 2: //  for Professor
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Number of Courses Taught: ");
                    int courses = Integer.parseInt(sc.nextLine());
                    people.add(new Professor(id, name, age, dept, title, courses));
                    break;
                case 3: // TA
                    System.out.print("Enter Program: ");
                    String taProgram = sc.nextLine();
                    System.out.print("Enter Year: ");
                    int taYear = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter GPA (0-4): ");
                    double taGpa = Double.parseDouble(sc.nextLine());
                    if(taGpa < 0 || taGpa > 4) throw new InputMismatchException("GPA must be 0-4.");
                    System.out.print("Enter Assigned Course: ");
                    String assignedCourse = sc.nextLine();
                    people.add(new TeachingAssistant(id, name, age, taProgram, taYear, taGpa, assignedCourse));
                    break;
                default: System.out.println("Invalid type selection.");
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void listPeople() {
        if(people.isEmpty()) {
            System.out.println("No people in the system.");
            return;
        }
        for(Person p : people) {
            System.out.println(p);
        }
    }

    public static void searchById() {
        System.out.print("Enter ID to search: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            boolean found = false;
            for(Person p : people) {
                if(p.id == id) {
                    System.out.println("Found: " + p);
                    found = true;
                }
            }
            if(!found) System.out.println("No person found with ID " + id);
        } catch(Exception e) {
            System.out.println("Invalid ID input.");
        }
    }

    public static void searchByName() {
        System.out.print("Enter Name to search: ");
        String name = sc.nextLine();
        boolean found = false;
        for(Person p : people) {
            if(p.name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + p);
                found = true;
            }
        }
        if(!found) System.out.println("No person found with name " + name);
    }

    public static void removePerson() {
        System.out.print("Enter ID to remove: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            boolean removed = people.removeIf(p -> p.id == id);
            if(removed) System.out.println("Person removed successfully.");
            else System.out.println("No person found with ID " + id);
        } catch(Exception e) {
            System.out.println("Invalid ID input.");
        }
    }

    public static void celebrateBirthday() {
        System.out.print("Enter ID of person: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            for(Person p : people) {
                if(p.id == id) {
                    p.celebrateBirthday();
                    return;
                }
            }
            System.out.println("No person found with ID " + id);
        } catch(Exception e) {
            System.out.println("Invalid ID input.");
        }
    }

    public static void showPerformance() {
        for(Person p : people) {
            if(p instanceof Evaluable) {
                System.out.println(p.name + ": " + ((Evaluable)p).evaluatePerformance());
            }
        }
    }

    public static void countdownMenu() {
        System.out.print("Enter number to start countdown: ");
        try {
            int n = Integer.parseInt(sc.nextLine());
            countdown(n);
        } catch(Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public static void countdown(int n) {
        if(n <= 0) {
            System.out.println("Done!");
            return;
        }
        System.out.println(n);
        countdown(n-1);
    }

    public static void saveToFile() {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("people.txt"))) {
            out.writeObject(people);
            System.out.println("Data saved successfully!");
        } catch(IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static void loadFromFile() {
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream("people.txt"))) {
            people = (ArrayList<Person>) in.readObject();
            System.out.println("Data loaded from file.");
        } catch(Exception e) {
            System.out.println("No saved data found.");
        }
    }
}
