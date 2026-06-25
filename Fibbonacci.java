package Fibbo;

import java.util.Scanner;

public class Fibbonacci {
    public static int checkFib(int n){
        int a=-1,b=1,c=0;
        for(int i=1;true;i++){
            c=a+b;
            a=b;
            b=c;
            if (c >= n) {
                if(c==n){

                    return i;
                } else {
                    break;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
//        long a=-1,b=1,c=0;
//        for(int i=1;i<=n;i++){
//            c=a+b;
//            a=b;
//            b=c;
//            System.out.println(b);
//        }
        int i=checkFib(n);
        if(i>0){
            System.out.println("it exist on " + i +"th");
        } else {
            System.out.println("not a fin num");
        }

    }
}
