import java.util.*;
public class Pro37
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter Two Number");
double cp=sc.nextDouble();
double sp=sc.nextDouble();
if(sp>cp)
{
System.out.println("Profit");
}
else if(sp<cp)
{
System.out.println("Loss");
}
else
{
System.out.println("both are equal No profit No Loss");
}
}
}

