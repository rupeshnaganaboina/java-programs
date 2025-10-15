import java.util.Scanner;
public class Bubblesort {
public static void main(String[] args){
Scanner s = new Scanner(System.in);	
System.out.println("enter array size:");
int size=s.nextInt();
System.out.println("enter "+size+" elements in the array:");
int a[]=new int[size];
for (int i=0;i<size;i++){
a[i]=s.nextInt();
}
//Bubble sort
System.out.println("array before sorting:");
for(int i=0;i<size;i++){
System.out.println(a[i] +" ");
}
for(int i=0; i<size-1;i++){
for(int j=0;j<size-1;j++){
if (a[j]>a[j+1]){
//swap a[j] and a[j+1]
int temp =a[j];
a[j] =a[j+1];
a[j+1]= temp;
}
}
}
System.out.println("\n array after sorting:");
for (int i=0; i<size; i++){
System.out.println(a[i]+" ");
}
s.close();
}
}


