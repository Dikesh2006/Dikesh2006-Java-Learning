import java.util.ArrayList;
import java.util.Collection;

class ArrayList2 {
    public static void main(String[] args) {
        Collection<Integer> c = new ArrayList<>();
        c.add(10);
        c.add(20);
        c.add(30);
        c.add(40);
        c.add(50);
        System.out.println("without remove Array - "+c);
            c.remove(20);
            System.out.println("size of ArrayList - "+c.size());
             System.out.println(c);
        };
    }

