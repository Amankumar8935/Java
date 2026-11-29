import java.io.*;
class table3
{
public static void main(String args[])
throws IOException
{
BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
int no,n,r;
System.out.println("Enetr any number");
no=Integer.parseInt(br.readLine());
n=1;
while(n<=10)
{
r=n*no;
System.out.println(r);
n=n+1;
}
}
}
