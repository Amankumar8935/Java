import java.io.*;
class result
{
public static  void main(String args[])
throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
Double h,e,m,s,sc,add;
System.out.println("Enetr marks each sub");
h=Double.parseDouble(br.readLine());
e=Double.parseDouble(br.readLine());
m=Double.parseDouble(br.readLine());
s=Double.parseDouble(br.readLine());
sc=Double.parseDouble(br.readLine());
add=((h+e+m+s+sc)*100)/500;
System.out.println("Subject name       Total marks            Obtabined marks         Grade");
System.out.println("=======================================================================");
System.out.println("Hindi              100                    "+h);
System.out.println("English            100                    "+e);
System.out.println("Mathamatics        100                    "+m);
System.out.println("Science            100                    "+s);
System.out.println("Social Science     100                    "+sc);
System.out.println("=======================================================================");
System.out.println("      Total marks  500    Total obtanied= " + add);
if(60<=add)
{
System.out.println("1st Division");
}
else if(40<=59)
{
System.out.println("2nd Division");
}
else if(33<=39)
{
System.out.println("3rd Division");
}
else
{
System.out.println("Faild");
}

}
}
