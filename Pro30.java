import java.util.*;
public class Pro30
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Number");
int num=sc.nextInt();
if(num%3==0 && num%5==0)
{
System.out.println("multiple of both 3 & 5");
}
else
{
System.out.println("Not a multiple of both 3 & 5");
}
}
}