import java.util.Scanner;
public class Q18{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<=9){
            System.out.println("single digit number");
        }
        else if(n<=99){
            System.out.println("double digit number");
        }
        else if(n<=999){
            System.out.println("triple digit number");
        }
        else{
            System.out.println("more than 3 digit number");
        }
        
    }
}