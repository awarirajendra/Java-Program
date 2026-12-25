import java.util.Scanner;
public class swap3
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
int A,B;
System.out.print("enter value of A");
A=scanner.nextInt();
System.out.print("enter value of B");
B=scanner.nextInt();
System.out.println("before swapping:A="+A+",B="+B);
int temp=A;
A=B;
B=temp;
System.out.println("after swapping:A="+A+",B="+B);
}
}
