import java.util.Scanner;
public class Interest
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter principle rate and time");
int pri=scanner.nextInt();
int rate=scanner.nextInt();
int time=scanner.nextInt();
int SI=(pri*rate*time)/100;
System.out.println("Simple Interest:"+SI);
}
}