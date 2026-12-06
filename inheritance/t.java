// extend interface
interface a {
    void methodA();
}

interface b extends a {
    void methodB();
}

class Test implements b {

    public void methodA() {
        System.out.println("method A");
    }

    public void methodB() {
        System.out.println("method B");
    }

    public static void main(String[] args) {
        Test t = new Test();

        t.methodA();
        t.methodB();
    }
}