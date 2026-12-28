import java.util.*;
public class Pro38
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Year");
int year=sc.nextInt();
if(year%4==0) 
{
if(year%100==0) 
{
if(year%400==0) 
{
System.out.println("Leap Year");
} 
else 
{
System.out.println("Not a Leap Year");
}
} 
else 
{
System.out.println("Leap Year");
}
} 
else 
{
System.out.println("Not a Leap Year");
}
}
}