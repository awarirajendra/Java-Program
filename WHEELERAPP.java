import java.util.*;
public class WHEELERAPP
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter total number of two wheeler ");
int v=sc.nextInt();
System.out.println("enter total number of four wheeler");
int w=sc.nextInt();
int fw=(w-2*v)/2;
int tw=v-fw;
System.out.println("Total 2 wheeler is:"+fw);
System.out.println("Total 4 Wheeler is:"+tw);
}
}
