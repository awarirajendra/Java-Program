import java.util.*;
public class Pro57
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Number");
int T=sc.nextInt();
for(int i=0;i<T;i++)
{
int XX=sc.nextInt();
int YY=sc.nextInt();
int buttonPresses=Math.abs(XX-YY);
System.out.println(buttonPresses);
}
}
}