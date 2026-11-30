// variable shadowing 

class parent {
    int x = 10;
}
class child extends parent {
    int x =20;
    public static void main(String[] args) {
        child c = new child();
        System.out.println("child to child "+c.x);
        parent d = new parent();
        System.out.println("parent to parent "+d.x);
        parent e = new child();
        System.out.println("parent to child "+e.x);
    

    }
}