import java.util.Scanner ;
public class Pallindrome {
    static int rev (int num ){
        int rev= 0 ;
        while (num!=0){
            rev = rev *10 + num % 10 ;
            num = num /10 ;

        }
        return rev ;
    }
    static boolean pall(int n ){
        
        int reverse = rev(n);
        if (reverse == n ){
            return true ;

        }
        else {
            return false ;
        }

        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = sc.nextInt();
        
        System.out.println(pall(num));
    }
    
}
