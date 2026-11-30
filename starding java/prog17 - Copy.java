class prog17 {
    void fun1(int a,int b){
        int sum =a+b;
        System.out.println( "we are in sum "+ sum);
    }
    public static void main(String[] args) {
         System.out.println("we are an main method");
       
        prog17 t = new prog17();
        t.fun1(67, 29);
    }
}
