
package homework2.String;
import java.util.Scanner;

public class Palidrome 
 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        String rev="";
        for(int i=s.length()-1;i>=0;i--)
        {
            rev=rev+s.charAt(i);
        }
            if(s.equals(rev))
            {
                System.out.println(" palindrome");  
            }
            
        else
            {
                System.out.println("not a palindrome");
            }
               
        }
        }

    

