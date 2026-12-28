import java.util.*;
public class Pro45
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Two number");
int a=sc.nextInt();
int b=sc.nextInt();
int minimum;
if(a<b)
{
minimum=a;
}
else
{
minimum=b;
}
System.out.println("Minimum:"+minimum);
}
}