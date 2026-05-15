import java.util.*;
class Randomnumbers{
	static int wincount=0;
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int sys=(int)(Math.random()*100)+1;
		valid(sys,sc);
		int acount=0;
		while(true){
			System.out.println("1. play again");
			System.out.println("2. stop here");
			acount++;
			int op=sc.nextInt();
			if(op==1){
				sys=(int)(Math.random()*100)+1;
				valid(sys,sc);
			}
			if(op==2){
				System.out.println("Thank you");
				System.out.println("winning:" + wincount);
				System.out.println("attempts: "+ acount);
				break;
			}
		}
		
    }
    public static boolean generate(int sys, Scanner sc){
        System.out.print("Enter num:");
        int user=sc.nextInt();
        System.out.println(user);
		int count=0;
        if(user==sys){
            System.out.println("Correct guess");
			wincount++;
            return true;
        }
        else if(user>sys){
            System.out.println("user is higher than guess");
        }
        else{
            System.out.println("user is lower then sys guess");
        }
        return false;
    }
	public static void valid(int sys, Scanner sc){
		int count=0;
		boolean won=false;
        while(count<3){
            won=(generate(sys,sc));
			if(won){
                break;
            }
            count++;
			if(count<3){
				System.out.println("Remaining attempts left: "+ (3-count));	
			}			
        }
		if(won){
			System.out.println("You Won");			
		}
		else{
			System.out.println("Game over");
			System.out.println("correct num " + sys);
		}
	}
}