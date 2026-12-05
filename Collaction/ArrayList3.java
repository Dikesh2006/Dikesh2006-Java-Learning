import java.util.ArrayList;
import java.util.List;

class ArrayList3 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add ("virat");
        list.add("rohit");
        list.add("rinku");
        list.add("sachin");
        list.add("jadeja");
        System.out.println(list);
        //add
        list.add(2,"pant");
        System.out.println(list);
    }
}
