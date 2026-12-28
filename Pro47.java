import java.util.*;
public class Pro47
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter Three Number");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
int minimum;
if(a<b && a<c)
{
minimum=a;
}
else if(b<a && b<c)
{
minimum=b;
}
else
{
minimum=c;
}
System.out.println("minimum:"+minimum);
}
}