import java.util.*;
public class Pro27
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter a character");
char ch=sc.next().charAt(0);
int num=(int)ch;
int num1=num-32;
int num2=num+32;
if(num1>=65 && num1<=90)
{
char up=(char)num1;
System.out.println("Upper:"+up);
}
else
{
char low=(char)num2;
System.out.println("Lower:"+low);
}
}
}