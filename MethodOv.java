public class MethodOv
{
static void display(int a)
{
System.out.println("Integer");
}
static void display(double a)
{
System.out.println("Double");
}
static void display(float a)
{
System.out.println("Float");
}
public static void main(String x[])
{
display(10);
display(10.5);
display(10.5f);
}
}
