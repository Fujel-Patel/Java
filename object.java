//---------------------(how to define Object)-------------

class employee{
    private int id;
    private  String name;


    public void setId(int n){
        this.id = n;
    }

    public int getId(){
        return id;
    }

    public void setName(String a){
        this.name = a;
    }

    public String getName(){
        return name;
    }
}

public class object {
    public static void main(String[] args) {
        employee E1 = new employee();
        E1.setId(1);
        E1.setName("Fujel");
        System.out.println(E1.getId());
        System.out.println(E1.getName());
    }
}
