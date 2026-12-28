import java.util.*;
public class Pro56
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Two Number");
int x=sc.nextInt();
int y=sc.nextInt();
if(x<y)
{
System.out.println("First");
}
else if(x>y)
{
System.out.println("Second");
}
else
{
System.out.println("Any");
}
}
}