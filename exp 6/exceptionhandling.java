package week6;
public class ExceptionHandling {
public static void main(String[] args) {
try {
int a=20,b=0,e;
e=a/b;
System.out.println(e);
}
catch(ArithmeticException e)
{
System.out.println("Arithmetic Exception:\n"+e);
}
finally{
System.out.println("finally is executed");
}
}
}
