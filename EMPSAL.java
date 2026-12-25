import java.util.*;
public class EMPSAL
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Employee Salary");
double basicSalary=20000;
double hra=basicSalary*0.10;
double da=basicSalary*0.05;
double totalSalary=basicSalary+hra+da;
double tax=totalSalary*0.02;
double netSalary=totalSalary-tax;
System.out.println("Net Salary="+netSalary);
}
}