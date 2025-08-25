import java.util.Scanner;
public class VoteCheck{
public static void main(String args[])
{
Scanner input = new Scanner(System.in);
int[] age=new int[10];
int i;
System.out.println("Enter your age: ");
for(i=0;i<10;i++)
{
age[i]= input.nextInt();
if(age[i] <0)
{
System.out.println("Invalid age" );
i--;
}

else if(age[i]>=18)
{
System.out.println("The student with the age "+ age[i]+ "can vote" );
}
else
{
System.out.println("The student with age " + age[i] + " cannot vote" );
}
}
input.close();
}
}
