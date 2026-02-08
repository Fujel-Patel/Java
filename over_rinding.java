// ******************  Method over-riding  ***********

class A{
    public int x;

    public int X(int n){
        return x;
    }

    public void math(){
        System.out.println("I am a class A method");
    }
}

class B extends A{
    public int y;

    public int Y(int n){
        return y;
    }

    @Override
    public void math(){
        System.out.println("I am a class B method");
    }
}

public class over_rinding {
    public static void main(String[] args) {
        A obj = new A();
        obj.math();
        
        B obj2 = new B();
        obj2.math();
    }
}
