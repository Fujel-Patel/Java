// ------------------------((constructor))---------------------

class employee{
    private int id;
    private  String name;
    
    // default constructor
    public employee(){
        id = 1001;
        name = "Fujel";
    }

    // constructor
    public employee(int myId, String myname){
        id = myId;
        name = myname;
    }

    public employee(int myId){
        id = myId;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}

public class constructor{
    public static void main(String[] args) {
        // employee E1 = new employee();   //in this line constructor will automaticaly invoked
        employee E1 = new employee(12, "Jafar");//Parameterized constructor
     //   employee E1 = new employee(12);//Parameterized constructor

        
        System.out.println(E1.getId());
        System.out.println(E1.getName());

    //     System.out.println(E2.getId());
    //     System.out.println(E2.getName());
    }
}