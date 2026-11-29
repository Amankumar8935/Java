import java.io.*;
class  rightangle
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int l,b;
double a;
System.out.println("Enter the first number");
l=Integer.parseInt(br.readLine());
System.out.println("Enter the second number");
b=Integer.parseInt(br.readLine());
a=(l*b)/2;
System.out.println("area of rightangle triangle is = " + a);
}
}