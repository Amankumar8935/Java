import java.io.*;
class if1
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader( new InputStreamReader(System.in));
System.out.println("Enetr length");
Int l=Integer.parseInt(br.readline());
System.out.println("Enetr breath");
Int b=Integer.parseInt(br.readline());
if(l==b)
{
System.out.println("This is squre length and breath");
}
else
{
System.out.println("This is rectangle length and breath");
}
}
}

