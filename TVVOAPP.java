import java.util.*;
public class TVVOAPP
{
public static void main(String x[])
{
int a=20;
Scanner sc=new Scanner(System.in);
System.out.println("By default volume of tv is:"+a);
System.out.print("Enter the volume that you want:");
int b=sc.nextInt();
System.out.println(a < b ? "Increased volume by:" + ( b - a):"Decreases the volume by:" + ( a - b ));
} 
}
