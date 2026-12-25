import java.util.Scanner;
public class LengthConverter
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("Enter length in centimeter");
double centimeters=scanner.nextDouble();
double meters=centimeters/100;
double kilometers=centimeters/100000;
System.out.printf("Meter=%.2f\n",meters);
System.out.printf("Kilometer=%.6f\n",kilometers);
scanner.close();
}
}