import java.util.Scanner;
public class Digit
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a number");
int num=scanner.nextInt();
int num1=num/100;
int num2=(num/10)%10;
int num3=num%10;
int total=num1+num2+num3;
System.out.println("Total:"+total);
}
}