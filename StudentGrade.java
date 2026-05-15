import java.util.*;
class StudentGrade{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("telugu:");
        int telugu=sc.nextInt();
        System.out.println("hindi:");
        int hindi=sc.nextInt();
        System.out.println("english:");
        int english=sc.nextInt();
        System.out.println("Math:");
        int math=sc.nextInt();
        System.out.println("science");
        int science=sc.nextInt();
        System.out.println("Social");
        int social=sc.nextInt();
        int total=(telugu+hindi+english+math+science+social);
        System.out.println("Total marks: " + total);
        if(fail(telugu,hindi,english,math,science,social)){
            System.out.println("Fail (one or more subjects are below 35)");
        }
        else{
            grade(total);
        }
    }
    public static void grade(int total){
        float sum=(total*100.0f)/600;
        System.out.println("Average Percentage: "+ sum );
        if(sum>=90){
            System.out.println("A grade");
        }
        else if(sum>=80){
            System.out.println("B grade");
        }
        else if(sum>=70)
        {
            System.out.println("C grade");
        }
        else if(sum>=50){
            System.out.println("D grade");
        }
        else{
            System.out.println("fail");
        }
    }
    public static boolean fail(int telugu,int hindi, int english,int math,int science, int social){
        if(telugu<35 || hindi<35|| english<35|| math<35||science<35||social<35){
            return true;
        }
        return false;
    }
}