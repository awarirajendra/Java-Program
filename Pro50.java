import java.util.*;
public class Pro50
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Two number");
int num1=sc.nextInt();
int num2=sc.nextInt();
int total=Math.abs(num1-num2);
if(total>=10)
{
System.out.println("Difference greater by 10");
}
else
{
System.out.println("Not a Difference by 10");
}
}
}