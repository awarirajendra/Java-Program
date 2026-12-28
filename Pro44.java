import java.util.*;
public class Pro44
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter Your basic Salary");
int salary=sc.nextInt();
int hra=salary*50/100;
int da=salary*25/100;
int total=salary+hra+da;
System.out.println("Gross Salary:"+total);
}
}