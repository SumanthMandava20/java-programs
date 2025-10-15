package week6;
public class  ArithmeticException
{
public static void main(String[] args)
{
try
{
int a=20,b=0,c;
c=a/b;
System.out.println(c);
}
catch(Exception e)
{
System.out.println("AirthmeticException:\n"+e);
}
finally
{ System.out.println("Finally is excueted");
}
}
}