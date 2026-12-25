import java.util.*;
public class Jar
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter how many candy you want");
int m=sc.nextInt();
int n=10;
int k=5;
if(m<=5 && m>0)
{
System.out.println("candy sold:"+m);
System.out.println("candy remaining:"+(n-m));
}
else
{
System.out.println("cant sell the many candy");
}
}
}