import java.util.*;
public class Result
{
public static void main(String x[])
{
Scanner xyz=new Scanner(System.in);
int sub1,sub2,sub3,sub4,sub5,sub6,agg,per;
System.out.println("Enter six subject marks of students");
sub1=xyz.nextInt();
sub2=xyz.nextInt();
sub3=xyz.nextInt();
sub4=xyz.nextInt();
sub5=xyz.nextInt();
sub6=xyz.nextInt();
agg=sub1+sub2+sub3+sub4+sub5+sub6;
per=agg/6;
String status="Fail ";
if(per>35)
{  
status="Pass ";
}
System.out.println(status +"  WITH  "+per +" % ");
}
}
