//method hiding
class parent {
    static void m1(){
        System.out.println("parent class in m1()");
    }

}
class child extends parent{
    static void m1() {
        System.out.println("child class in m1()");
    }
    public static void main(String[] args) {
        // parent a = new parent();
        // child b = new child();
        // parent c = new child();
        // a.m1();
        // b.m1();
        // c.m1();
       
        
    }
}
