import java.util.LinkedList;
import java.util.Collection;
class a {
    public static void main(String[] args) {
        Collection<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
        list.remove(20);
        System.out.println(list);
        list.add(40);
        System.out.println(list);
        Collection<String> list1 = new LinkedList<>();
        list1.add("virat");
        list1.add("rohit");
        list1.add("rinku");
        System.out.println(list1);
        list1.add(2,"sachin");
        System.out.println(list1);
    }
}