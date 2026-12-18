//is black

class e {
    
public static void main(String[] args) {
//     System.out.println("".isBlank());
// System.out.println("   ".isBlank());
// System.out.println("Java".isBlank());
String s = "Java";

StringBuilder sb = new StringBuilder("Java");

System.out.println(s.contentEquals(sb));
System.out.println(s.equals(sb));

}

   


}
