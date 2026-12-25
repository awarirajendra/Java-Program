import java.util.*;
public class MPAPP
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Monkey");
int m=sc.nextInt();
System.out.println("enter peanuts per monkey");
int b=sc.nextInt();
System.out.println("enter peanuts in per monkey");
int p=sc.nextInt();
System.out.println("enter total banana");
int tb=sc.nextInt();
System.out.println("enter total peanuts");
int tp=sc.nextInt();
int tm=(tb/b)+(tp/p);
int fm=(tb%b)+(tp%p);
int t=m-(tm-fm);
System.out.println(+t);
}
}