import java.util.*;
public class Pro55
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Number");
int ra=sc.nextInt();
double bonus;
if(ra>8)
{
bonus=0.15;
}
else if(ra>=5 && ra<=8)
{
bonus=0.10;
}
else
{
bonus=0.0;
}
System.out.printf("%.0f%%Bonus\n",bonus*100);
}
}