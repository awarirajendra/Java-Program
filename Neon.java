import java.util.Scanner;
public class Neon
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a number");
int num=scanner.nextInt();
int squr=num*num;
int squr1=num/10;
int squr2=num%10;
int total=squr1+squr2;
if(num==total)
{
System.out.println("it is a neon number");
}
else{
System.out.println("it is not a neon number");
}
}
}