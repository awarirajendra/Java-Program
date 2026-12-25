public class booleanandLoOp
{
public static void main(String[] args)
{
int a=10;
int b=20;
boolean x=(a++ > 10)&&(++b > 20);
boolean y=(a++ == 10)||(++b == 22);
System.out.println(a);
System.out.println(b);
System.out.println(x);
System.out.println(y);
}
}