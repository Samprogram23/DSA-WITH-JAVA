public class count {
    static void countDown(int n) {
        // Base case
        if (n == 0) {
            return;
        }
        System.out.println(n);
        countDown(n - 1);
    }
    
    public static void main(String[] args) {
        
    }
}
