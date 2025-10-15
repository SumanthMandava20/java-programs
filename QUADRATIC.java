import java.util.Scanner;
public class Quadratic
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
// Input coefficients
System.out.print("enter value of a:");
double a=sc. nextDouble();
System.out. println("enter value of b:");
double b=sc. nextDouble();
System.out.println("enter value of c:");
double c=sc. nextDouble();
// calculate discriminant
double d=b*b-4*a*c;
if(d>0)
{
// Two real and distinct roots
double root1=(-b+Math.sqrt(d)) / (2*a);
double root 2=(-b-Math.sqrt (d)) / (2*a);
System.out.println("roots are real and different");
System.out.println("root 1="+root1);
System.out.println("root 2="+root2);
}
else if(d==0)
{
// Two real and equal roots
double root= -b / (2*a);
System.out.println("roos are real and equal.");
System.out.println("root="+root);
}
else
{
// complex roots
double realpart = -b / (2*a);
double imagpart=Math.sqrt(-d) / (2*a);
System.out println(roots are complex  and different.");
System.out println("root 1="+ realpart + "+" + imagpart  + "i");
Systemout.println("root 2="+ realpart + "-" + imagpart + "i");
}
sc.close();
}
}|