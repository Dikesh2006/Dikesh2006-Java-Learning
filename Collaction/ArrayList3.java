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
        //get
        System.out.println(list.get(2));
        System.out.println(list);
        //set
        list.set(5, "vaibhav");
        System.out.println(list);
        // remove
        list.remove(0);
        System.out.println(list);
        //remove value
        list.remove("rinku");
        System.out.println(list);

        //index value
        System.out.println(list.indexOf("sachin"));
    }
}
