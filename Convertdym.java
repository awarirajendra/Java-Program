import java.util.Scanner;
public class Convertdym
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter a day");
int days=scanner.nextInt();
int years=days/365;
days=days-(years*365);
int months=days/30;
days=days-(months*30);
int weeks=days/7;
System.out.println("Years="+years);
System.out.println("Months="+months);
System.out.println("Weeks="+weeks);
}
}
