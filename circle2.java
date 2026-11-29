import java.io.*;
class  circle2
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
double a,r;
double p=3.14;
System.out.println("Enter the first number");
r=Double.parseDouble(br.readLine());
a=r*r*p;
System.out.println("are of circle is = " + a);
}
}