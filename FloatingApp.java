public class FloatingApp
{
public static void main(String x[])
{
float minValue=Float.MIN_VALUE;
float maxValue=Float.MAX_VALUE;
System.out.println("Range of floating is");
System.out.println(minValue+"\t TO "+minValue);
int memSize=Float.SIZE;
System.out.println("Memory size of floating value"+(memSize/8)+"BYTE");
}
}
