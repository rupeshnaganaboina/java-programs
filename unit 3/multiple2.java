interface A {
void show ();
}
class B {
void display() {
System.out.println("printable");
}
}
class c extends B implements A {
public void show() {
System.out.println("showable");
}
}
class multiple2 {
public static void main(String [] args) {
c obj= new c();
obj.show();
obj.display();
}
}
