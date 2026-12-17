class d {
    public static void main(String[] args) {
        String s1=new String("JAVA");
        String s2 = new String("JAVA");

        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));
        StringBuilder sb=new StringBuilder("JAVA");
        System.out.println(s1.equals(sb));
        StringBuilder sb1 = new StringBuilder("JAVA");
        System.out.println(s1.equals(sb1));
        StringBuilder sb2 = new StringBuilder("JAVA");
        System.out.println(sb1.equals(sb2));
        StringBuilder sb3=sb2;
        System.out.println(sb2.equals(sb3));
    }
}
