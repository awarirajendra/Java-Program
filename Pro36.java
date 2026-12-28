import java.util.*;
public class Pro36
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Character");
char ch=sc.next().charAt(0);
if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z')) 
{
System.out.println("Alphabet");
}
else
{
System.out.println("Not Alphabet");
}
}
}