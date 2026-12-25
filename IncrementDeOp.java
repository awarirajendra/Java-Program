public class IncrementDeOp
{
public static void main(String x[])
{
int a=10;
int b=a++ + ++a;
int c=--b + a++;
System.out.println(a);
System.out.println(b);
System.out.println(c);
}
}