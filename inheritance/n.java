//object as a method Arguments inheritance as run time polymorphism.
class animal {
   void eat(){
    System.out.println("Animal eat food ");
   }
}
class dog extends animal{
    void bark(){
        System.out.println("Dog barking");
    }
    void display(animal a){
        a.eat();
    }
}
class Test{
    public static void main(String[] args) {
        animal a= new animal();
        dog b=new dog();
        b.display(b);
    }
}


