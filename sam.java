public class sam {
    static void show(int n){
       
}
        System.out.println("stack"+"-"+n);
       // n--;
        show(n-1);
        System.out.println("heap"+"-"+n);
    }
    public static void main(String[] args) {
        show(5);
    }
}
