// public class prog9 {
//     public static void main(String[] args) {
        
//         int sum = 0;
        
//         for(int i=1 ; i<=10; i++){
//         sum = sum + i;
//         }
//           System.out.println(sum);
        
//     }
// }

// class main {
//     public static void main(String[] args) {
//         int n= 10;
//         int mul = 1;

//         for (int i = 1; i <= n; i++) {
//             mul = mul * i;
//         }

//         System.out.println(mul);
//     }
// }

/**
 * prog9
 */
//  class t9 {
//  public static void main(String[] args) {
//     int n = 50;
//     long a = 1;
//     for(int i= 1; i<=n; i++ ){
//         a = a + i;
         
//     System.out.println(a);

//     }
//     System.out.println(a);
//  }
    
// }

import java.util.Scanner;

class EvenOdd {
public static void main(String[] args) {


    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int n = sc.nextInt();

    if (n % 2 == 0) {
        System.out.println("Even Number");
    } else {
        System.out.println("Odd Number");
    }

    sc.close();
}
 


}
