// =============)))Inheritance(((===========

class Base{
    int x;

    public void setx(int x){
        this.x = x;
    }

    public int getx(){
        return x;
    }

    public void printme(){
        System.out.println("Hey");
    }
}

class Derived extends Base{
    int y;

    public void sety(int y){
        this.y = y;
    }

    public int gety(){
        return y;
    }    
}

public class inheritance {
    public static void main(String[] args) {
        Derived d = new Derived();    // This is a inheritance
        d.setx(100);
        System.out.println(d.getx());
    }
}
