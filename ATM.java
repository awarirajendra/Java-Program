import java.util.*;
public class ATM
{
public static void main(String[] args)
{
double poojaac=9000;
Scanner sc=new Scanner(System.in);
System.out.println("enter how much amount u want to withdraw");
int a=sc.nextInt();
double x=poojaac-a;
double y=x-0.50;
poojaac=y;
System.out.println(0<x ? "your account balance is:"+(y):"You dont have Enouge balance");
}
}
