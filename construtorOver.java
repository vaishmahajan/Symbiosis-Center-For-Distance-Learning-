class Student {
    int id;
    String name;
    int age;

    // Constructor 1: Default constructor
    Student() {
        id = 0;
        name = "Unknown";
        age = 0;
        System.out.println("Default Constructor called");
    }

    // Constructor 2: Parameterized constructor with 2 parameters
    Student(int i, String n) {
        id = i;
        name = n;
        age = 0;
        System.out.println("Constructor with 2 parameters called");
    }

    // Constructor 3: Parameterized constructor with 3 parameters
    Student(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
        System.out.println("Constructor with 3 parameters called");
    }

    // Method to display student details
    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        // Call default constructor
        Student s1 = new Student();
        s1.display();

        // Call constructor with 2 parameters
        Student s2 = new Student(101, "Nikita");
        s2.display();

        // Call constructor with 3 parameters
        Student s3 = new Student(102, "Ravi", 20);
        s3.display();
    }
}
