public class printtable {
    static void printTable(int n, int range) {
        // Base case
        if (range == 0) {
            return;
        }
        printTable(n, range - 1);
 System.out.println(n + " x " + (range) + " = " + (n * range));
    } 
    public static void main(String[] args) {
        printTable(5,10);
    } 
        
    }           
    
