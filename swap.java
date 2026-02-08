public class swap {
    public static void main(String[] args) {
        int a, b;
        swaps(10, 20);
    }
    public static void swaps(int a, int b){
        int c = a;
        a = b;
        b = c;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
