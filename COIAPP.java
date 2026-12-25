import java.util.*;
public class COIAPP
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter principle rate time");
double P=sc.nextDouble();
double R=sc.nextDouble();
double T=sc.nextDouble();
double compoundInterest=P*(Math.pow((1+R/100),T))-P;
System.out.println("the compound interest is:="+compoundInterest);
}
}