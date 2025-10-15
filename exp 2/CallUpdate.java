import java.util.Scanner;
import java.sql.*;
class CallUpdate
{
public static void main(String args[])
{
try
{
Class.forName("com.mysql.cj.jdbc.Driver");
String url="jdbc:mysql://localhost:3306/dgdb";
String username="root";
String password="";
Connection con=DriverManager.getConnection(url,username,password);
Scanner sc=new Scanner(System.in);
System.out.println("enter roll number:");
String roll=sc.nextLine();
System.out.println("enter name to be update:");
String name=sc.nextLine();
CallableStatement cst=con.prepareCall("{call UpdateP(?,?)}");
cst.setString(1,name);
cst.setString(2,roll);
int exec=cst.executeUpdate();
if(exec>0)
{
System.out.println(" table updated successfully!");
}
con.close();
}
catch(Exception e)
{
System.out.println(e);
}}}


