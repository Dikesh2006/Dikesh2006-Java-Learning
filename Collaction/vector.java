import java.util.Vector;

class test {
    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>();

        // Add elements
        v.add(10);
        v.add(20);
        v.add(30);
        v.add(40);

        System.out.println(v);

        System.out.println("Element: " + v.get(2));

        v.remove(1);

        System.out.println("After Remove: " + v);

        System.out.println("Size: " + v.size());
    }
}