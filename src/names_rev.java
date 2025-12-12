import java.util.Scanner;
public class names_rev {
    public static void main(String[] args) {
        System.out.println("Enter the name");
        Scanner sc = new Scanner(System.in);
        String name =  sc.nextLine();
        System.out.println("Enter the surname");
        String sur_name = sc.nextLine();
        System.out.println(sur_name + " " +  name);

    }
}
