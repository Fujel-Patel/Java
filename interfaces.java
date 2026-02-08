// -------------->interface<---------------

interface horn  {
    public void hornOn();
    public void hornOf();
}

interface light {
    public void lightOn();
    public void lightOf();
}

class car implements horn, light{
    public void hornOn(){
        System.out.println("pop pop po po po....");
    }
    public void hornOf(){
        System.out.println("honr of");
    }

    public void lightOn(){
        System.out.println("sup, The Light is on");
    }
    public void lightOf(){
        System.out.println(" The Light is of");
    }
}

public class interfaces {
    public static void main(String[] args) {
        car c1 = new car();
        c1.hornOn();
        c1.lightOn();
        c1.hornOf();
    }
}
