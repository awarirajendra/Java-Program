import java.util.Scanner;
public class Loop23
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter first and second number");
int num=scanner.nextInt();
int num1=num/100;
int num2=num%10;
int total=num1+num2;
System.out.println("Total="+total);
}
}
