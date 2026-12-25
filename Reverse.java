import java.util.Scanner;
public class Reverse
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a number");
int num=scanner.nextInt();
int num1=num%10;
int num2=(num/10)%10;
int num3=num/100;
System.out.println("Reverse:"+num1+num2+num3);
}
}