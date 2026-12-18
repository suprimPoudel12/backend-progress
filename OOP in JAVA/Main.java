class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " eats food.");
    }

    void walk() {
        System.out.println(name + " walked a few steps.");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name); // Passes name to Animal's constructor
    }

    void bark() {
        System.out.println(name + " barked!!! vowww!!");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog("Buddy");

        myDog.eat(); // Inherited from Animal
        myDog.walk(); // Inherited from Animal
        myDog.bark(); // Dog's own method
    }
}
