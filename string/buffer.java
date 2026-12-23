public class buffer {
      public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Hello");

        // Append
        sb.append(" Java");
        System.out.println("Append: " + sb);

        // Insert
        sb.insert(5, " World");
        System.out.println("Insert: " + sb);

        // Replace
        
        sb.replace(0, 5, "Hi");
        System.out.println("Replace: " + sb);

        // Delete
        sb.delete(0, 3);
        System.out.println("Delete: " + sb);

        // Reverse
        sb.reverse();
        System.out.println("Reverse: " + sb);

        // Length
        System.out.println("Length: " + sb.length());

        // Capacity
        System.out.println("Capacity: " + sb.capacity());
    }
}

