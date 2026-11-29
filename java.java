import java.io.*;
class java
{
public static void main(String arg[])
throws IOException
{
BufferedReader br = new BufferedReader( new InputStreamReader(System.in));
int intnumber = 0;
float floatnumber = 0.0f;
{
System.out.println("Enter the number");
intnumber= Integer.parseInt(br.readLine());
System.out.println("Enyer the float number");
floatnumber=Float.parseFloat(br.readLine());
}
System.out.println("intnumber =" + intnumber);
System.out.println("floatnumber =" + floatnumber);
}
}



