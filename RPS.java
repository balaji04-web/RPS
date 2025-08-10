import java.io.*;
import java.util.*;
import java.lang.*;
public class RPS 
{
    String com[]={"R","P","S"};
    Random r=new Random();
        Scanner sc=new Scanner(System.in);
    int user=0;
    int comp=0;
    int total=5;
    String input,Com,username,optname;
    
    
    public void game()
    {
        System.out.println("Enter the user name ");
    username=sc.nextLine();
    System.out.println("Enter the oppenent name ");
    optname=sc.nextLine();
        
        while(user<total && comp<total)
        {
        System.out.println("\n Enter Your Choice(R,P,S)");
        input=sc.nextLine().toUpperCase();
        Com=com[r.nextInt(com.length)];
        if(Com.equals(input))
        {
            System.out.println(" tie...");
            
        }
            else
            {
        switch(input)
        {
            case "R":
            if(Com.equals("S"))
            {
                System.out.println(username+" Wins....");
                user++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            else
            {
                System.out.println(optname+" Wins....");
                comp++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            break;
            
            case "P":
            if(Com.equals("R"))
            {
                System.out.println(" User Win....");
                user++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            else
            {
            System.out.println(" Computer Win....");
                comp++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            break;
            
            case "S":
            if(Com.equals("P"))
            {
                System.out.println(" User Win....");
                user++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
                }
            else
            {
                System.out.println(" Computer Lose....");
                comp++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
                }
            break;
            default:
            {
                System.out.println(" Enter the correct letters like (R,P,S)");
            }
        }
            }
            if(comp==total)
            {
                System.out.println("\n"+optname+" Wins...");
            }
            else if(user==total)
            {
                System.out.println("\n"+username+" Wins...");
            }
            else
            {
                
            }
                
        }
        
    }
    public static void main(String args[])
    {
        RPS rps=new RPS();
        rps.game();
    }
}