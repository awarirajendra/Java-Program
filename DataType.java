import java.util.Scanner;
public class DataType
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
int intValue;
float floatValue;
double doubleValue;
char charValue;
boolean booleanValue;
System.out.print("enter an integer");
intValue=scanner.nextInt();
System.out.print("enter an float");
floatValue=scanner.nextFloat();
System.out.print("enter an double");
doubleValue=scanner.nextDouble();
System.out.print("enter an character");
charValue=scanner.next().charAt(0);
System.out.print("enter an boolean");
booleanValue=scanner.nextBoolean();
System.out.println(intValue);
System.out.println(floatValue);
System.out.println(doubleValue);
System.out.println(charValue);
System.out.println(booleanValue);
scanner.close();
}
}