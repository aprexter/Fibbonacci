package Fibbo;

public class MAx {
    public  static int maxOdd(int a[]){
        int lar=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){

            if(a[i]%2!=0 && a[i]>lar){
                lar=a[i];
            }
        }
        return lar;
    }
    public  static int minEven(int a[]){
        int lar=Integer.MAX_VALUE;
        for(int i=0;i<a.length;i++){

            if(a[i]%2==0 && a[i]<lar){
                lar=a[i];
            }
        }
        return lar;
    }
    public static void main(String[] args) {
        int a[]={2,5,3,7,4,2,8,9,10,34,99,11};
        int n=maxOdd(a);
        System.out.println("max Odd is "+ n);
        int m=minEven(a);
        System.out.println("min even is "+ m);
    }
}
