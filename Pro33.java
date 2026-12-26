import java.util.*;
public class Pro33
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Three Angle");
double a=sc.nextDouble();
double b=sc.nextDouble();
double c=sc.nextDouble();
if(a==b && b==c)
{
System.out.println("Equilateral Triangle");
}
else if(a==b || b==c || a==c)
{
System.out.println("Isoscelence Triangle");
}
else
{
System.out.println("Scelence Triangle");
}
}
}