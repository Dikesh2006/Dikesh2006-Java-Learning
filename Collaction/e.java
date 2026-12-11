  import java.util.LinkedList;

public class e {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);
        list.add(90);
        list.add(100);

        int sum = 0;
        int i = 0;

        while (i < list.size()) {
            sum += list.get(i);
            i++;
        }

        System.out.println("LinkedList: " + list);
        System.out.println("Total Sum: " + sum);
    }
}  

