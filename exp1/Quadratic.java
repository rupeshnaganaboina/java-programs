import java.util.Scanner;
public class Quadratic{
public static void main(String[]arrgs)
{
Scanner Sc=new Scanner(System.in);
System.out.print("enter value of a:");
Double a=Sc.nextDouble();
System.out.print("enter value of b:");
Double b=Sc.nextDouble();
System.out.print("enter value of c:");
Double c=Sc.nextDouble();
Double d=b*b-4*a*c;
if(d>0){
Double root1=(-b+Math.sqrt(d))/(2*a);
Double root2=(-b+Math.sqrt(d))/(2*a);
System.out.print("roots are real and different");
System.out.print("root1="+root1);
System.out.print("root2="+root2);
}
else if(d==0)
{
Double root=-b/(2*a);
System.out.print("roots are real and equal");
}
else{
Double realpart=-b/(2*a);
System.out.print("root are complex and different");
Double imagpart=Math.sqrt(-d)/(2*a);
System.out.print("root1="+realpart+"+"+imagpart+"i");
System.out.print("root2="+realpart+"-"+imagpart+"i");
}
Sc.close();
}
}


