 class b {
    public static void main(String[] args) {

        String s = "welcome to Java ";

        int count = 0;

        for (char ch : s.toCharArray()) {
            count++;
        }

        System.out.println(count);
    }
}

