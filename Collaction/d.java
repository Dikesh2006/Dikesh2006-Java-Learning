import java.util.LinkedList;

 class d {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        for (int i = 10; i <= 100; i += 10) {
            list.add(i);
        }

        System.out.println(list);
    }
}