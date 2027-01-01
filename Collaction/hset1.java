//wap to remove duplicate from hashset

import java.util.HashSet;

class hset1 {
public static void main(String[] args) {
int arr[] = {10, 20, 30, 20, 40, 10,10,6,44,44,56,56, 50};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println("After removing duplicates: " + set);
    }

}

