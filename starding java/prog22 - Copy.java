// class prog22 {
//     public static void main(String[] args) {

//         int[] arr = new int[5];
            
//         for (int i = 0; i < 5; i++) {
//             arr[i] = 10 + (i * 10);
//             System.out.println(arr[i]);
//         }
//     }
// }


// class ArraySum {
//     public static void main(String[] args) {

//         int arr[] = {10, 20, 30, 40, 50};
//         int sum = 0;

//         for (int i = 0; i < arr.length; i++) {
//             sum = sum + arr[i];
//         }

//         System.out.println("Array Sum = " + sum);
//     }
// }


// class Largest {
//     public static void main(String[] args) {

//         int arr[] = {10, 50, 20, 5, 40};

//         int largest = arr[0];

//         for (int i = 1; i < arr.length; i++) {
//             if (arr[i] > largest) {
//                 largest = arr[i];
//             }
//         }

//         System.out.println("Largest Number = " + largest);
//     }
// }

class Shortest {
    public static void main(String[] args) {

        int arr[] = {10, 50, 20, 5, 40};

        int Shortest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i]  < Shortest) {
                Shortest = arr[i];
            }
        }

        System.out.println("Largest Number = " + Shortest);
    }
}

