import java.util.*;
public class INAPP
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter principle rate time");
double P=sc.nextDouble();
double R=sc.nextDouble();
double T=sc.nextDouble();
double I=(P*R*T)/100;
System.out.println("the simple interest is:="+I);
}
}