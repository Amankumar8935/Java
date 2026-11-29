import java.io.*;
class grade
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
double a,b,c,d,e,f,g;
System.out.println("Enter the CGPA sem-1 Number ");
a=Double.parseDouble(br.readLine());
System.out.println("Enter the CGPA sem-2 Number ");
b=Double.parseDouble(br.readLine());
System.out.println("Enter the CGPA sem-3 Number ");
c=Double.parseDouble(br.readLine());
System.out.println("Enter the CGPA sem-4 Number ");
d=Double.parseDouble(br.readLine());
System.out.println("Enter the CGPA sem-5 Number ");
e=Double.parseDouble(br.readLine());
System.out.println("Enter the CGPA sem-6 Number ");
f=Double.parseDouble(br.readLine());
g=a+b+c+d+e+f/6;
if(9>=g)
{
System.out.println("Your grade  A+");
}
 else if(8>9)
{
System.out.println("Your grade  A");
}
else if(6.5>8)
{
System.out.println("Your grade  B");
}
else if(5>6.5)
{
System.out.println("Your grade  c");
}
 else if(g<5)
{
System.out.println("Your grade  D");
}
else
{
System.out.println("your result is fail");
}
}
}
