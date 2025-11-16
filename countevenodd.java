public class countevenodd {
    static void countEvenOdd(int n, int evenCount, int oddCount) {
        // Base case
        if (n == 0) {
            System.out.println("even count: " + evenCount);
            System.out.println("odd count: " + oddCount);
            return;                 
    }
    if(n%2==0){
        countEvenOdd(n/10, evenCount+1, oddCount);
    }else{
        countEvenOdd(n/10, evenCount, oddCount+1);
    }
    
    }
    public static void main(String[] args) {
                countEvenOdd(100,0,0);
}
}