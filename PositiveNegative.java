import java.util.Scanner;
public class PositiveNegative{
public static void main(String args[])
{
Scanner input = new Scanner(System.in);
int i;
int[] n= new int[5];
for(i=0;i<5;i++)
{
System.out.println("Enter a no. : ");
n[i]=input.nextInt();
if(n[i]>0)
{
System.out.println(n[i] +"is positive" );
}
else if(n[i]<0)
{
System.out.println(n[i]+ "is negative");
}
else
{
System.out.println(n[i]+ "is zero");
}
}
for(i=0;i<5;i++)
{
if(n[i]>0)
{
 if(n[i]%2==0)
 {
  System.out.println(n[i] + " is even" );
 }
 else
 {
 System.out.println(n[i] + " is odd" );
 }
}
}

if(n[0]> n[4])
{
System.out.println(n[0] + " is greater than " + n[4]);
}
if(n[0]<n[4])
{
System.out.println(n[0] + "is less than " + n[4]);
}
if(n[0]==n[4])
{
System.out.println(n[0] + " is equal to "+ n[4]);
}
input.close();
}
}
