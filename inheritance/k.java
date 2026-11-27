//Method Overloading = Compile-time Polymorphism
//Jab ek hi class mein same method name hota hai, lekin parameters alag hote hain (number, type, ya order), to use Method Overloading kehte hain.

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
    public static void main(String[] args) {
        Calculator g= new Calculator();
        int a=12;
        int b=23;
        int c=45;
      g.add(a, b);
      g.add(a, b, c);

      System.out.println(g.add(a, b));
      System.out.println(g.add(a, b, c));
   }
    
}
