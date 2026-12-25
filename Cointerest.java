import java.util.Scanner;
public class Cointerest
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a principle rate and time");
System.out.print("Enter Principal: ");
double principal=scanner.nextDouble();
System.out.print("Enter Rate");
double rate=scanner.nextDouble();
System.out.print("Enter Time");
double time=scanner.nextDouble();
double compoundInterest=principal*(Math.pow((1+rate/100),time))-principal;
System.out.printf("Compound Interest=%.2f\n",compoundInterest);
}
}