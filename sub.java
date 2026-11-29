import java.io.*;

class sub
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int a,b,c;
System.out.println("enter the number");
a=Integer.parseInt(br.readLine());
System.out.println("enter the number");
b=Integer.parseInt(br.readLine());
c=a-b;
System.out.print("subtraction no = " + c);
}
}

