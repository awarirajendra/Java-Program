import java.util.*;
public class TWOANGLE
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter a two values");
int a=sc.nextInt();
int b=sc.nextInt();
int c=180-(a+b);
System.out.println("third angle is "+c);
}
}