import java.util.*;
public class UTLAPP
{
public static void main(String x[])
{
Scanner xyz=new Scanner(System.in);
System.out.println("Enter character from keyboard");
char ch=xyz.nextLine().charAt(0);
System.out.println("Before conversion "+ch);
if(ch>=65 && ch<=90)
{
int lascii=(int)ch+32;
ch=(char)lascii;
}
else
{ 
int  uascii=(int)ch-32;
ch=(char)uascii;
}
System.out.println("After conversion "+ch);
}
}
