import java.io.*;
class swapping
{
public static void  main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int a,b,t;
System.out.println("enter the number");
a=Integer.parseInt(br.readLine());
System.out.println("enter second number");
b=Integer.parseInt(br.readLine());
System.out.println("before swapping");
System.out.println("first number="+a+"\n second number="+b);
t=a;
a=b;
b=t;
System.out.println("after swapping");
System.out.println("first number="+a+"\n second number="+b);
}
}