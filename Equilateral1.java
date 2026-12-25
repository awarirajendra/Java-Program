import java.util.*;
public class Equilateral1
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter a values");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
if(a==b && b==c)
{
System.out.println("it is an equilateral triangle");
}
else if(a==b || b==c || a==c)
{
System.out.println("it is an isoscales triangle");
}
else
{
System.out.println("it is an scalene triangle");
}
}
}
