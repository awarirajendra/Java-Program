import java.util.*;
public class BillWithDisApp
{
public static void main(String x[])
{
Scanner xyz=new Scanner(System.in);
System.out.println("Enter quantity and rate of product");
int qty=xyz.nextInt();
int rate=xyz.nextInt();
int total=qty*rate;
String msg="Bill without discount";	 
if(total>2000)
{msg="Bill with discount";
int dis=total*10/100;
total=total-dis;
}
System.out.println(msg+total);
}
}
