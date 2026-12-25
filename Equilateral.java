import java.util.Scanner;
public class Equilateral
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter side of triangle");
int side=scanner.nextInt();
double area=(Math.sqrt(3)/4)*side*side;
System.out.println("Area:"+area);
}
}
