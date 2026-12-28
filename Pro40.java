import java.util.*;
public class Pro40
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a character or digit special symbol");
char character=sc.next().charAt(0);
if(Character.isLetter(character))
{
System.out.println("Alphabet");
}
    else 
if(Character.isDigit(character))
{
System.out.println("Digit");
}
else
{
System.out.println("Special Symbol");
}
}
}