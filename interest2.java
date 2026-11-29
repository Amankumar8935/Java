import java.io.*;
class  interest2
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 double p,r,t,a;

System.out.println("Enter the principle value");
p=Integer.parseInt(br.readLine());
System.out.println("Enter the rate");
r=Integer.parseInt(br.readLine());
System.out.println("Enter the time");
t=Integer.parseInt(br.readLine());
a=(p*r*t)/100;
System.out.println("The simple interest is = " + a);
}
}