import java.util.Scanner;
public class Q16{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%2==0 && n%5==0 && n%8!=0){
            System.out.println(n + " is divisible by both 2 and 5 but not by 8");
        }
        else{
            System.out.println(n + " is not divisible by both 2 and 5");
        }
    }
}