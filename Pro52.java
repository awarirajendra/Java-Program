import java.util.*;
public class Pro52
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Two Number");
int per=sc.nextInt();
int inc=sc.nextInt();
if(per>=75 && inc<200000)
{
System.out.println("You are Eligible");
}
else
{
System.out.println("You are not Eligible");
}
}
}