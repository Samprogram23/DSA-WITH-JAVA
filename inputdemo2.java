
import java.util.Scanner;
public class inputdemo2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner("hello how are you");
        while(sc.hasNext()){
            System.out.println(sc.next());
        }
        sc.close();
    }
}
