//inheritance
class parent{
    parent(){
        System.out.println("perametarless");
    }
    parent(int a){
 System.out.println("peramiterrish");
    }
}


class child extends parent{
    child(){
super(10);
    }
    public static void main(String[] args) {
        child c = new child();
    }
}