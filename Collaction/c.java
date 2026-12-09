import java.util.LinkedList;
class c {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // Add elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("LinkedList: " + list);

        // Add at specific index
        list.add(2, 25);
        System.out.println("After Add: " + list);

        // Get element
        System.out.println("Get Element: " + list.get(1));

        // Update element
        list.set(1, 15);
        System.out.println("After Update: " + list);

        // Remove element
        list.remove(2);
        System.out.println("After Remove: " + list);

        // Find size
        System.out.println("Size: " + list.size());

        // Search element
        System.out.println("Contains 30: " + list.contains(30));

        // First and Last element
        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        // Print using for-each loop
        System.out.println("All Elements:");

        for (int num : list) {
            System.out.println(num);
        }
        System.out.println("all elements: " + list);
    }
}