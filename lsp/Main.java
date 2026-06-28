package lsp;

interface Animal {
    void makeSound();
}

interface Walkable {
    void walk();
}

class Dog implements Animal, Walkable {
    @Override
    public void makeSound() {
        System.out.println("Dog barks.");
    }

    @Override
    public void walk() {
        System.out.println("Dog is walking.");
    }
}

class Fish implements Animal {
    @Override
    public void makeSound() {
        System.out.println("Fish makes a sound.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Fish fish = new Fish();

        dog.makeSound();
        dog.walk();

        fish.makeSound();
    }
}