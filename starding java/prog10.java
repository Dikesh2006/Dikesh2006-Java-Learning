/**
 * prog10
 */
class prog10 {
public static void main(String[] args) {
    int n = 37856;
    int a = n/10000;
    int b = (n/1000)%10;
    int c = (n/100)%10;
    int d = (n/10)%10;
    int e = n%10;
    int sum = a+b+c+d+e;
    int f = 1%10;
    System.out.println(sum);
    System.out.println(f);


}
    
}