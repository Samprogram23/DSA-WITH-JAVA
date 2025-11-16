public class first {
    void disp(){
        System.out.println("not staic");
    }
    static void show(int x, int y){
        System.out.println("Hello World");
    }
    public static void main(String[] args) {
        show(10,20);
        first obj = new first();
        obj.disp();
    }
}
