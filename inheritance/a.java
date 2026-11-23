//types of inheritance
//1. single lavel,2 multilavel,3.hybrid, 4. hirachikal , 5. multipal
class GrandParent{ 
 int a=20;
 public void m1(){
    System.out.println("i am a grandparent");
 }
}
class Parent extends GrandParent{
    public int b=2;
    protected void m2(){
        System.out.println("i am parent");
    }
}
class Child extends Parent {
    public void m3 (){
        System.out.println("child class");
    }
    public static void main(String[] args) {
        Child c = new Child();
        c.m1();
        c.m2();
        c.m3();
    }

}