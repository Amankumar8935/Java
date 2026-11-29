import java.io.*;
class  area2
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int l,b,a;
System.out.println("Enter the first number");
l=Integer.parseInt(br.readLine());
System.out.println("Enter the second number");
b=Integer.parseInt(br.readLine());
a=l*b;
System.out.println("are of rectangle  is = " + a);
}
}