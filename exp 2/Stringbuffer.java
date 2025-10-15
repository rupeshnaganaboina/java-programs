//Java program to illustrate the java.lang.Stringbuffer.delete()
import java.lang.*;
public class  Stringbuffer
{
public static void main(String[] args)
{
	StringBuffer sb1 = new Stringbuffer("Hello world");
	sb1.delete(0,6);
	System.out.println(sb1);
	StringBuffer sb2 = new Stringbuffer("some content");
	System.out.println(sb2);
	sb2.delete(0,sb2.length());
	System.out.println(sb2);
	StringBuffer sb3 = new StringBuffer("Hello world");
	sb3.deletecharAt(2);
	System.out.println(sb2);
}}