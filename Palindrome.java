import java.util.*;

class Palindrome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     System.out.print("Enter a string: ");
      String str = sc.nextLine();

       String rev = new StringBuilder(str).reverse().toString();

      if (str.equalsIgnoreCase(rev))
       System.out.println("Palindrome");
     else
        System.out.println("Not a Palindrome");
    }
}