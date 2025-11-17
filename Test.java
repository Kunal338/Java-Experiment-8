// Custom Exception Classes
class Ex1 extends Exception {}
class Ex2 extends Ex1 {}
class Ex3 extends Ex2 {}

// Class A
class A {
    void display() throws Ex1 {
        throw new Ex1();
    }
}

// Class B
class B extends A {
    void display() throws Ex2 {
        throw new Ex2();
    }
}

// Class C
class C extends B {
    void display() throws Ex3 {
        throw new Ex3();
    }
}

// Test Class
public class Test {
    public static void main(String[] args) {
        A obj = new C();   // Upcasting
        System.out.println("Kunal 24csu338");

        try {
            obj.display(); // Calls C.display() (Runtime Polymorphism)
        }
        catch (Ex3 e) {
            System.out.println("Caught Exception from Class C");
        }
        catch (Ex2 e) {
            System.out.println("Caught Exception from Class B");
        }
        catch (Ex1 e) {
            System.out.println("Caught Exception from Class A");
        }
    }
}
