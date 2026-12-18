class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " eats good.");
    }
}

class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name);
        this.breed = breed;

    }

    void eat() {
        super.eat();
        System.out.println(name + " the " + breed + " also loves bones");

    }

    void bark() {
        System.out.println(name + "Barked!");

    }

    public static void main(String[] args) {
        Dog dog1 = new Dog("ruto", "husky");
        dog1.eat();
        dog1.bark();

    }
}
