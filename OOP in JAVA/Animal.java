
public class Animal {
    void eat() {
        System.out.println("Animal eat");
    }

    void walk() {
        System.out.println("Animal walked a few steps");
    }

    public static void main(String[] args) {
        Dog dog1 = new Dog();
        dog1.walk();
        dog1.bark();

    }

}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog barked!!! vowww!!");

    }

    // void walk() {
    // System.out.println("Dog walked a few steps");
    // }

}
