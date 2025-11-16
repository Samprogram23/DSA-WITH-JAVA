public class factorial {
    static void fact(int n, int result) {
        //small problem 
        if(n==1){
            System.out.println(result);
            return;
        }

        fact(n-1,result*n);
    }

    public static void main(String[] args) {
        fact(5,1);
    }
}
