import java.util.*;
public class Pro51
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Three Number");
int p=sc.nextInt();
int q=sc.nextInt();
int r=sc.nextInt();
int middle=(p>q)?(p<r?p:(q>r?q:r)):(q<r?q:(p>r?p:r));
System.out.println("Middle:"+middle);
}
}