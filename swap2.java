import java.util.Scanner;
public class swap2
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter value of A");
int A=scanner.nextInt();
System.out.print("enter value of B");
int B=scanner.nextInt();
A=A+B;
B=A-B;
A=A-B;
System.out.println("A="+A);
System.out.println("B="+B);
}
}