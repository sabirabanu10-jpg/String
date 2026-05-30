
package homework2.String;

 

    import java.util.Scanner;
public class Reverse {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();
        String words[]=s.split("");
        String result="";
        
      for(int i=0;i<words.length;i++)
       {
           StringBuilder sb=new StringBuilder(words[i]);
        sb.reverse();
        result=result+sb.toString()+" ";
       }
               System.out.println("reverse is " +  result.trim()); 
    }
      
}

    

