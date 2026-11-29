import java.io.*;
class positive
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int p;
System.out.println("enter any number");
p=Integer.parseInt(br.readLine());
if(p>0)
{
System.out.println("this is positive number");
}
}
}