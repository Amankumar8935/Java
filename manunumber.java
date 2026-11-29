import java.io.*;
class manunumber
{
public static void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.println("Enetr 1 number for addition"); 
System.out.println("Enetr 2 number for subtraction"); 
System.out.println("Enetr 3 number for multiplication"); 
System.out.println("Enetr 4 number for division"); 
System.out.println("Enetr your choose");
int ch=Integer.parseInt(br.readLine());
switch(ch)
{
case 1: System.out.println("Enetr any number");
        int a=Integer.parseInt(br.readLine());
         System.out.println("Enetr another number");
        int b=Integer.parseInt(br.readLine());
        System.out.println("Enetr the addtion is="+(a+b));
break;
case 2: System.out.println("Enetr any number");
        int c=Integer.parseInt(br.readLine());
         System.out.println("Enetr another number");
        int d=Integer.parseInt(br.readLine());
        System.out.println("Enetr the subtraction is="+(c-d));
break;

case 3: System.out.println("Enetr any number");
        int e=Integer.parseInt(br.readLine());
         System.out.println("Enetr another number");
        int f=Integer.parseInt(br.readLine());
        System.out.println("Enetr the multiplication is="+(e*f));
break;

case 4: System.out.println("Enetr any number");
        int g=Integer.parseInt(br.readLine());
         System.out.println("Enetr another number");
        int h=Integer.parseInt(br.readLine());
        System.out.println("Enetr the divisions is="+(g/h));
break;

default:
        System.out.println("Enetr valid number");

}
}
}