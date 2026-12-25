import java.util.Scanner;
public class Palindrome
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a numbers");
int num=scanner.nextInt();
String revars=new StringBuilder(String.valueOf(num)).reverse().toString();
if (String.valueOf(num).equals(revars))
{
System.out.println("it is a palindrome");
}
else{
System.out.println("it is not a palindrome");
}
}
}
