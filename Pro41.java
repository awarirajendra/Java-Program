import java.util.*;
public class Pro41
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Three Number");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
if(a>b && b>c)
{
System.out.println("Greater number:"+a);
}
else if(b>a && b>c)
{
System.out.println("Greater number:"+b);
}
else
{
System.out.println("Greater number:"+c);
}
}
}