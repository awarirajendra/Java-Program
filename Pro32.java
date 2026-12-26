import java.util.*;
public class Pro32
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a three Angle");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
int sum=a+b+c;
if(sum==180)
{
System.out.println("vaild Triangle");
}
else
{
System.out.println("Not Valid Triangle");
}
}
}