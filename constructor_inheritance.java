// ------------------------>constructor inheritance<------------------

class Base{
    public Base(){
        System.out.println("I am a Base class constructor");
    }

    public Base(int x){
        System.out.println("The value of X is = " + x);
    }
}

class Derived extends Base{
    public Derived(){
        System.out.println("I am Derived class constructor");
    }

    public Derived(int x, int y){
        super(x);
        System.out.println("The value of Y is = " + y);
    }
}

class DerivedChild extends Derived{
    public DerivedChild(){
        System.out.println("I am a DerivedChild class constructor");
    }

    public DerivedChild(int x, int y, int z){
        super(x, y);
        System.out.println("The value of z is  = " + z);
    }
}

public class constructor_inheritance {
    public static void main(String[] args) {
        DerivedChild D = new DerivedChild(10, 20, 30);
    }
}
