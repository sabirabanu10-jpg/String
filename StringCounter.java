package homework2.String;

import java.util.Scanner;
public class StringCounter 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the sentence:");
         String  s= sc.nextLine();
        
         int chars=0;
         for(int i=0;i<s.length();i++)
         {
          if(s.charAt(i)!= ' ')
           
             { 
                 chars++;
             }
           
         }
          System.out.println("TOTAL NO OF WORDS WITHOUT SPACES " + chars);
         
         String sd="aeiouAEIOU";
              int vowels=0;
              for(int i=0;i<s.length();i++)
                  {
                      if(sd.indexOf(s.charAt(i)) !=-1)
                              {
                                  vowels++;
                              }
                                       }
              System.out.println("TOTAL NO OF VOWELS" +  vowels);

         String[] words = s.trim().split("\\s+");
        int wordCount = s.trim().isEmpty() ? 0 : words.length;

         System.out.println("TOTAL NO OF words" +  wordCount);
         
    }
}

