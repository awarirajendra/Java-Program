import java.util.*;
public class Pro53
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Number");
int num=sc.nextInt();
int firstDigit=num/100;
int lastDigit=num%10;
if(firstDigit>lastDigit)
{
System.out.println("Large Digit:"+firstDigit);
}
else
{
System.out.println("Large Digit:"+lastDigit);
}
}
}