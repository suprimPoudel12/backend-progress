class Animal2 {
    void makeSound() {
        System.out.println("Animal's sound!!!");
    }

}

class Dog extends Animal2 {
    @Override
    void makeSound() {
        System.out.println("voww!!!");
    }
}

class Cat extends Animal2 {
    @Override
    void makeSound() {
        System.out.println("meow!!!");
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        Animal2[] pets = { new Dog(), new Cat(), new Animal2() };
        for (Animal2 pet : pets) {
            pet.makeSound();
        }

    }
}