class Student {
    int id;
    String name;

    // Default Constructor
    Student() {
        id = 0;
        name = "Unknown";
        System.out.println("Default Constructor called");
    }

    // Parameterized Constructor
    Student(int i, String n) {
        id = i;
        name = n;
        System.out.println("Parameterized Constructor called");
    }

    // Method to display student details
    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        // Calling default constructor
        Student s1 = new Student();
        s1.display();

        // Calling parameterized constructor
        Student s2 = new Student(101, "Nikita");
        s2.display();
    }
}
