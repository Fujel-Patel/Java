class circles{
    private double radius;
    double pi = 3.145;
    private double A;
    
    public void setRadius(double r){
        this.radius = r;
    }

    public double getRadius(){
        return radius;
    }

    public double areaofCirlce(){
        A = pi * radius *radius;
        System.out.println(A);
        return A;
    }
}

public class circle{
    public static void main(String[] args) {
        circles c = new circles();
        c.setRadius(23);
        System.out.println(c.getRadius());
        c.areaofCirlce();
    }
}
