//inheritance in constrructor
class parent {
    parent(int a){
System.out.println("peramiterish");
    }
    parent(){
        System.out.println("peramiterless");
    }
}
class child extends parent{
    public static void main(String[] args) {
        child c=new child();
        
    }
}
