/**
 * reverse
 */
public class reverse {

    public static void main(String[] args) {
        int num = 7879 ;
        int rev = 0 ;//9787
        while (num!=0){
            rev = rev * 10 + num % 10;
            num = num /10 ; 

        }
        System.out.println(rev);
    }
}