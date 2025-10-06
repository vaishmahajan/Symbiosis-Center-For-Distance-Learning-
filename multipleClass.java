// File name: MainClass.java
class ClassA {
    void displayA() {
        System.out.println("This is ClassA.");
    }
}

class ClassB {
    void displayB() {
        System.out.println("This is ClassB.");
    }
}

public class MainClass {
    public static void main(String[] args) {
        ClassA objA = new ClassA();
        ClassB objB = new ClassB();

        objA.displayA();
        objB.displayB();
    }
}

