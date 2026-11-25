//method overriding in java 
class parent{
    void property(){
        System.out.println("gold+land+money");
    }
    void marrige(){
        System.out.println("marry me deepika");
    }
}
class child extends parent{
    void marrige(){
        System.out.println("marry me ankita");
    }
    public static void main(String[] args) {
        child c=new child();
        c.property();
        c.marrige();
    }

}