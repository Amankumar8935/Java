import java.io.*;
class age
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int a,b,c;
System.out.println("Enter the first age");
a=Integer.parseInt(br.readLine());
System.out.println("Enter the second age");
b=Integer.parseInt(br.readLine());
System.out.println("Enter the third age");
c=Integer.parseInt(br.readLine());
if(a > b && a>c)
{
System.out.println("first person is oldest");
}
else if(b > c)
{
System.out.println("second person is oldest");
}
else
{
System.out.println("third person is the oldest age");
}
}
}