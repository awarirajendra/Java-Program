import java.util.Scanner;
public class FirstLast
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a number");
int num=scanner.nextInt();
int first=num/100;//4
int last=num%10;//6
System.out.println("First:"+first+""+"Last"+last);
}
}