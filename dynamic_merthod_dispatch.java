// ---------------------->dynamic method dispatch<---------------------------

class phone{
    public void on(){
        System.out.println("hey,Phone is on");
    }

    public void call(){
        System.out.println("hey,take the call");
    }
}

class smartphone extends phone{
    public void on(){
        System.out.println("hey,smartPhone is on");
    }

    public void music(){
        System.out.println("play music");
    }
}

public class dynamic_merthod_dispatch {
    public static void main(String[] args) {
        phone p = new smartphone();
        p.on();
        p.call();
        // p.music();    //it's give error,because music is a smartphone class method and this method is not over-ride
    }
}
