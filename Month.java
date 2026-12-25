import java.util.*;
public class Month
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter a months in total days");
int months=sc.nextInt();
switch(months)
{
case 1:
System.out.println("Jan has 31 days");
break;
case 2:
System.out.println("Feb has 28 to 29 days");
break;
case 3:
System.out.println("Mar has 31 days");
break;
case 4:
System.out.println("April has 30 days");
break;
case 5:
System.out.println("May has 31 days");
break;
case 6:
System.out.println("Jun has 30 days");
break;
case 7:
System.out.println("July has 31 days");
break;
case 8:
System.out.println("Aug has 31 days");
break;
case 9:
System.out.println("Sep has 30 days");
break;
case 10:
System.out.println("Oct has 31 days");
break;
case 11:
System.out.println("Nov has 30 days");
break;
case 12:
System.out.println("Dec has 31 days");
break;
default:
System.out.println("invalid month or input");
}
}
}