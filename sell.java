import java.io.*;
class sell
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int s,c;

System.out.println("Enetr the selling price");
s=Integer.parseInt(br.readLine());
System.out.println("Enetr the cost price");
c=Integer.parseInt(br.readLine());
if(s>c)
{
System.out.println("profit");
}
else
{
System.out.println("in loss is time");
}
}
}
