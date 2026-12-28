import java.util.*;
public class Pro46
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a three number");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
int maximum;
if(a>b && a>c)
{
maximum=a;
}
else if(b>a && b>c)
{
maximum=b;
}
else
{
maximum=c;
}
System.out.println("Maximum:"+maximum);
}
}