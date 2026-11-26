class i {
    final void m1(){
        System.out.println("final m1 class");
    }
    void m2(){
        System.out.println("m2 class");
    }
}
class j extends i{
   void m2(){
    System.out.println("m2 chaged");

   }
   public static void main(String[] args) {
    j c = new j();
    c.m1();
    c.m2();

   }
}
