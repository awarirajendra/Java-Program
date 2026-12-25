import java.util.*;
public class LeapYear
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Year");
int day=sc.nextInt();
if(day%4==0 || day%4==0 || day%400==0)
{
System.out.println("this is a leap year");
}
else
{
System.out.println("this is a not leap year");
}
}
}