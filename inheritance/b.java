//hierchical inheritance
class Parent {
    int a =20;
    void m1(){
        System.out.println("parent m1 method");
    }
}
class Child1 extends Parent{
    void m2(){
        System.out.println("child1 method");
    }
}
class Child2 extends Parent{
    void m3(){
        System.out.println("child2 method");
    }
}
class driver {
    public static void main(String[] args) {
    Child1 c1 = new Child1();
    Child2 c2 = new Child2();
    c1.m1();
    c1.m2();
    System.out.println(c1.a);
    c2.m3();
    System.out.println(c2.a);
    c2.m1(); 
    }
   
}
