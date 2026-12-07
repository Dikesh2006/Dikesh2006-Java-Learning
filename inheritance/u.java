interface Calculator {
   default void m1() {
        System.out.println("Default method m1 in Calculator interface");
    }
    static void m2() {
        System.out.println("Static method m2 in Calculator interface");
    }
    
}
class Test implements Calculator {
    public static void main(String[] args) {
        Test t = new Test();
        t.m1(); // Calling default method
        Calculator.m2(); // Calling static method
    }
}

