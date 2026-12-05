import java.util.*;
class Main{
    public static void toh(int n,int t1,int t2, int t3){
        if(n==0){
            return;
        }
        toh(n-1,t1,t3,t2);
        System.out.println("Move disk "+n+" from tower "+t1+" to tower"+ t2);
        toh(n-1,t3,t2,t1);
    }
    public static void main( String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of disks");
        int n=sc.nextInt();
        System.out.println("Enter the number of the first tower(t1)");
        int t1=sc.nextInt();
         System.out.println("Enter the number of the second tower(t2)");
        int t2=sc.nextInt();
         System.out.println("Enter the number of the third tower(t3)");
        int t3=sc.nextInt();
        toh(n,t1,t2,t3);
    }
} 