import java.util.*;
public class FibonacciSeries{
public static void main(String []args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number:");
int n=sc.nextInt();
int a=0,b=1,i=0;
while(i<n){
System.out.print(a+" ");
int c=a+b;
a=b;
b=c;
i++;
}
}
}