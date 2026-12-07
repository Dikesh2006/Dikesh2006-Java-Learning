interface v {
   default void m1(){
        System.out.println("method m1");
    };

}
interface w extends v {
    default void m2(){
        System.out.println("method m2");
    };
}
interface x extends w {
    default void m3(){
        System.out.println("method m3");
    };
}

class Test implements v {
    public static void main(String[] args) {
        Test t = new Test();
        t.m1();
      
    }
}
class Test1 implements w {
    public static void main(String[] args) {
        Test1 t = new Test1();
        t.m1();
        t.m2();
        
    }
}