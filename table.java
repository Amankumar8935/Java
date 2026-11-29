import java.io.*;
class table
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.println("Enetr the number");
int no=Integer.parseInt(br.readLine());
System.out.println("Enetr same number");
int no2=Integer.parseInt(br.readLine());
System.out.println("your table is here"); 
while(no<=no2*10)
{
System.out.println(no);
no=no+no2;
}
}
}

