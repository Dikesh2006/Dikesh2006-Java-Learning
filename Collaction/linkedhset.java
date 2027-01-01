import java.util.LinkedHashSet;

public class linkedhset {
    public static void main(String[] args) {

        int[] arr = {20, 56, 56, 43, 43, 56, 67, 68, 89};

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        System.out.println(set);
    }
}