import java.util.*;
public class Pro49
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Marks");
int num=sc.nextInt();
System.out.println((num>=90)? "Excellent":(num>=75)? "Good":(num>=50)? "Average":"Poor");
}
}