import java.io.*;
class even2
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int n;
System.out.println("enter the any number");
n=Integer.parseInt(br.readline());
if(n%2==0)
{
System.out.println("this number is even");
}
}
}