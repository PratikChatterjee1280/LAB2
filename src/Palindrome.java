import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args){
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int original_number = num;
        int rnum = 0;
        int temp;

        while(num !=0){
            temp = num % 10;
            num = num / 10;
            rnum = rnum * 10 + temp;

        }
        if(rnum == original_number){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}
