//"interface in multiple inheritance"
 interface father {
    void gardening();
}
interface mother{
    void cooking();
}
 class child implements father,mother {
public void gardening(){
    System.out.println("child class gardening father");
}
public void cooking(){
    System.out.println("child class mother cooking");
}
    }
    class test {
        public static void main(String[] args) {
            child c= new child();
            c.cooking();
            c.gardening();
        }
    }