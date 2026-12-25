import java.util.Scanner;
public class Cube
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a cube");
int num=scanner.nextInt();
int cube=num*num*num;
System.out.println("Cube="+cube);
}
}