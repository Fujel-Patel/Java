
class method {
    private int id;
    private String name;

    public void setId(int n){
        id = n;
    }

    public void setName(String a){
        name = a;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

}

public class getter_setter {
    public static void main(String[] args) {
        method m = new method();
        m.setId(10);
        m.setName("fujel");
        System.out.println( m.getId());
        System.out.println(m.getName());
    }
}
