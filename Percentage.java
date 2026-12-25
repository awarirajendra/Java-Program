import java.util.Scanner;
public class Percentage
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter subject of marks");
int subject1=scanner.nextInt();
int subject2=scanner.nextInt();
int subject3=scanner.nextInt();
int subject4=scanner.nextInt();
int subject5=scanner.nextInt();
int total=subject1+subject2+subject3+subject4+subject5;
double percentage=total/5;
System.out.print("Total:"+total);
System.out.print("Percentage:"+percentage);
}
}