import java.io.*;
class  level
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int a,m=0;
System.out.println("level 1");
System.out.println(" Q1 10+10-5=?");
a=Integer.parseInt(br.readLine());
if(a==15)
m=m+1;
System.out.println("Q2. (50*2)/20=?");
a=Integer.parseInt(br.readLine());
if(a==5)
m=m+1;
if(m==2)
{
System.out.println("Level 2");
System.out.println(" Q1 10+10=?");
a=Integer.parseInt(br.readLine());
if(a==20)
m=m+1;
System.out.println("Q2. (50*2)/10=?");
a=Integer.parseInt(br.readLine());
if(a==10)
m=m+1;
if(m==4)
{
System.out.println("level 3");
System.out.println(" Q1 10+10-10=?");
a=Integer.parseInt(br.readLine());
if(a==10)
m=m+1;
System.out.println("Q2. (100*2)/20=?");
a=Integer.parseInt(br.readLine());
if(a==10)
m=m+1;
if(m==6)
System.out.println("you have cleared alll the level");
else
System.out.println("you dont have cleared level 3");
}
else
System.out.println("you dont have cleared level 2");
}
else
System.out.println("you dont have cleared level 1");
}
}
