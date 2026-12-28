import java.util.*;
public class Pro58
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Number");
int wa=sc.nextInt();
double ab=sc.nextInt();
if(wa%5==0 && ab>=(wa+0.50))
{
ab-=(wa+0.50);
}
System.out.printf("%.2f\n",ab);
}
}