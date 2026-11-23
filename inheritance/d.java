//role of constructor in inheritance


class parent {
  parent(int a){
    System.out.println("parent class constructor");
}
     int b = 20;
}
 class child extends parent{
   int x =50;
  child(){
    super(10);

   }
   public static void main(String[] args) {
    child c= new child();
    System.out.println(c);
    System.out.println(c.b);
   }
 }