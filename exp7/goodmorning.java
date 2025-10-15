class GoodMorningThread extends Thread 
{
public void run()
{
try{
while(true) {
System.out.println("Good Morning");
Thread.sleep(1000);
}
}catch(interuptedexception e){
System.out.println(e);
}
}
}
class hellothread extends Thread {
public void run() {
try {
while(true) {
System.out.print("hello");
thread.sleep("2000");
}
}catch(interruptedexception e) {
System.out.println(e);
}
}
}
class welcomethread extends thread [
public void run() {
try {
while(true){
System.out.println('welcome");
thread.sleep(3000);
}
}catch(interruptedexception e) {
System.out.println(e);
}
}
}

public class MainThread{
public Static void main(String[] args) {
goodMorningThread t1=new GoodMorningThread();
HelloThread t2 =new HelloThread();
welcomethread t3=new WelcomeThread();
t1.start();
t2.start();
t3.start();
}
}
