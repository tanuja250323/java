class Student
{
int rollno;
String name;
void displaydetails()
{
System.out.println("Roll Number="+rollno);
System.out.println("Name="+name);
}
public static void main(String args[])
{
Student s1=new Student();
s1.rollno=101;
s1.name="Rahul";
s1.displaydetails();
}
}
