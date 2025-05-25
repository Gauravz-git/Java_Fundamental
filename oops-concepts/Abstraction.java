/* Abstraction */

abstract class Animal{
    abstract void makeSound(); //abstract method

    public void eat() {
        System.out.println("This Animal eats food.");
    }
}

class Dog extends Animal{
    public void makeSound(){
        System.out.println("Dog barks");
    }
}

class Main {
    public static void main(String[] args){
        Dog d = new Dog();
        d.makeSound();
        d.eat();
    }
}