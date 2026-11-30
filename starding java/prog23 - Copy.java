class prog23{
    public static void main(String[] args) {
        int n=665543234;
        int r=0;
        int d =0;
        while(n!=0){
          d=n%10;
          r=r*10+d;
          n=n/10;
          System.out.print(d);

        }
    }
}