// Interface definition
interface Animal {
    void sound(); // abstract method
    void sleep();
}

// Class implementing interface
class Dog implements Animal {
    public void sound() {
        System.out.println("Dog says: Woof Woof");
    }

    public void sleep() {
        System.out.println("Dog is sleeping");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
        dog.sleep();
    }
}
