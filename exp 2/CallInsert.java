import java.util.Scanner;
import java.sql.*;
class CallInsert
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
System.out.println("enter name:");
String name=sc.nextLine();
System.out.println("enter address:");
String addr=sc.nextLine();
CallableStatement cst=con.prepareCall("{call InsertP(?,?,?)}");
cst.setString(1,roll);
cst.setString(2,name);
cst.setString(3,addr);
int exec=cst.executeUpdate();
if(exec==1)
{
System.out.println(" a new student was inserted successfully!");
con.close();
}
catch(Exception e)
{
System.out.println(e);
}}}


