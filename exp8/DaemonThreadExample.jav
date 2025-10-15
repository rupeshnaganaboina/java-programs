class MyDemonThread extends Thread {
public void run() {
try {
while (true) {
System.out.printyln(Thread.currentThred().getname() +":DaemonThread running....");
Thread.sleep(1000);
}
}catch(Interruptedexception e){
System.out.println(e);
}finally {
System.out.println("Damon Thread exiting...");
}
}
}
class MyuserThread  extends Thread {
public void run() {
try{
for(int i=1;i<=5;i++) {
System.out.println(Thread.currentThread().getname() +":user Thread running" +i);
Thread.sleep(500);
}
}catch(Interruptedexception e) {
System.out.println(e);
}
}
}
public class DaemonThreadExample {
public static void main(String[] args) {
MyDaemonThread damonThread = new MyDaemonThread();
MyuserThread userThread =new MyuserThread();
demonThread.setDaemon(true);
daemonThread.setName("Daemon thread");
userThread.setName("user Thread");
daemonThread.start();
userThread.start();
try {
userThread.join();
}catch(Interruptedexception e){
System.out.println(e);
}
System.out.println("Main Thread finished,program will exit once user threads are done.");
}
}

