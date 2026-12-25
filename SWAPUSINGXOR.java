public class SWAPUSINGXOR
{
public static void main(String x[])
{
int a,b;
a=5;
b=4;
System.out.println("Before Swapping");
System.out.printf("A=%d\tB=%d\n",a,b);
a=a^b;
b=a^b;
a=a^b;
System.out.println("After Swapping");
System.out.printf("\nA=%d\tB=%d\n",a,b);
}
}