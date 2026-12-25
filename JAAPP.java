import java.util.*;
public class JAAPP
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("enter the price of tax no.1:");
int tax1=sc.nextInt();
System.out.print("enter the price of tax no.2:");
int tax2=sc.nextInt();
System.out.println((tax1<tax2)?(tax1<tax2?"first"+tax1:"second"+tax2):(tax2<=tax1?"second"+tax2:"first"+tax1));
}
}