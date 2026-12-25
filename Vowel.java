import java.util.*;
public class Vowel
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter a character");
char ch=sc.next().charAt(0);
if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
{
System.out.println("is vowel");
}
else
{
System.out.println("is not vowel");
}
}
}