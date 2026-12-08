import java.util.ArrayList;

class b {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        int sum = 0;
        int i = 0;

        while(i < list.size()) {
            sum = sum + list.get(i);
            i++;
        }

        System.out.println("Sum = " + sum);
    }
}
