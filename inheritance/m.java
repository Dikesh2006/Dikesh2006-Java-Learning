//Covariant Return Type
class Animal{ 
    Animal getAnimal(){
      System.out.println("return animal");
      return new Animal();
    }

}
class Dog extends Animal{
    Dog getAnimal(){
        System.out.println("return dog");
        return new Dog();
    }}

    class test{
    public static void main(String[] args) {
        Dog d =new Dog();
        d.getAnimal();    
}}