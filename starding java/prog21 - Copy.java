class prog21 {
    int a ;
    int b ;
    int c= a+b; 


public static void main(String[] args) {
    prog21 t = new prog21();
    t.a=23;
    t.b=20;
    t.c= t.a+t.b;
    System.out.println( "main method"+t.c);
}
}
