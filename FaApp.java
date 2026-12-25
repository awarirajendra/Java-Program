import java.util.Scanner;
public class FaApp
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter temperature in fahrenheit");
double fahrenheit=scanner.nextDouble();
double celsius=(fahrenheit-32)*5/9;
System.out.printf("Celsius=%.2f\n",celsius);
scanner.close();
}
}