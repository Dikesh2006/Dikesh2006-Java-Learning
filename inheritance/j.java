//Method Overriding = Runtime Polymorphism
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    void sound() {
        System.out.println("Dog barks");
    }
 public static void main(String[] args) {
    Dog a=new Dog();
a.sound();
}
}