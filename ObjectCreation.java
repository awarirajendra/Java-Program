class Student
{
static int count=0;
Student()
{
count++;
}
}
public class ObjectCreation
{
public static void main(String x[])
{
Student s1=new Student();
Student s2=new Student();
Student s3=new Student();
System.out.println(Student.count);
}
}