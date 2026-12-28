import java.util.*;
public class Pro42
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter Your Age");
int age=sc.nextInt();
if(age>=18)
{
System.out.println("Eligible For a vote");
}
else
{
System.out.println("Not Eligible For a vote");
}
}
}