package Recursion;
import java.util.*;

public class Revision {

    static void print(int a,int n){
        if(a>=n){
            return;
        }
        System.out.print(a+" ");
        print(++a,n);
    }


    static int fibo(int n){
        if(n<2){
            return 1;
        }

        return fibo(n-1) + fibo(n-2);
        
    }

    static int Bs(int[] arr,int start,int end,int target){
        if(start>=end){
            return -1;
        }

        int mid=start+(end-start)/2;

        if(arr[mid]==target){
            return mid;
        }else if(arr[mid]<target){
            return Bs(arr,mid+1,end,target);
        }else{
            return Bs(arr,start,mid-1,target);
        }
    }

    static int fact(int n){
        if(n<=9){
            return 1;
        }
        return n*fact(n-1);
    }

    static int sum(int n){
        if(n<=1){
            return 1;
        }

        return n%10+sum(n/10);
    }
    static int sum=0;

    static void rev(int n){
        if(n<=9){
            sum=sum*10+n;
            return;
        }

        sum=sum*10+n%10;

        rev(n/10);
        
    }

    static int rev1(int n){
        if(n<=9){
            return n;
        }
        int dig=(int)(Math.log10(n));

        return ((n%10)*((int)Math.pow(10,dig)))+rev1(n/10);

    }

/*     static int rev2(int n){
        int dig=(int)(Math.log10(n))+1;

        return helper(n,dig);

    } */

    /* static int helper(int n,int dig){
        if(n<=9){
            return n;
        }

        int rem=n%10;
        return rem*((int)Math.pow(10,dig-1)) + helper(n/10,dig-1);
    } */

/*     static int cntZeros(int n,int cnt){
        return helper(n,cnt);
    } */

/*     static int helper(int n,int cnt){
        if(n==0){
            return cnt;
        }
        if(n%10 ==0 ){
            return helper(n/10,++cnt);
        }
        return helper(n/10, cnt);
    
    } */


    static boolean isSorted(int[] arr,int i){

        if(i+1>=arr.length){
            return true;
        }

        if(arr[i]<arr[i+1]){
            return isSorted(arr, ++i);
        }else{
            return false;
        }
    }

    //static ArrayList<Integer> list=new ArrayList<>();

    /* static void findFirst(int[] arr,int i,int target){
        if(i==arr.length){
            return;
        }

        if(arr[i]==target){
            list.add(i);
        }
        findFirst(arr, ++i, target);


    } */

    static ArrayList<Integer> findIndex(int[] arr,int i,int target,ArrayList<Integer> list){
        if(i==arr.length){
            return list;
        }
        if(arr[i]==target){
            list.add(i);
        }
        return findIndex(arr, ++i, target, list);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        // print number from 1 to n

         int n=1030203;

        /* print(0,n); */



        /* System.out.println(fibo(n)); */
        int[] arr={1,4,2,0,4,5};

        //System.out.println(Bs(arr,0,arr.length-1,4));


        //System.out.println(fact(n));

        //System.out.println(sum(n));
        // rev(n);

        //System.out.println(sum);

        //System.out.println(rev1(n));

        //System.out.println(cntZeros(n, 0));
        //System.out.println(isSorted(arr,0));

        //System.out.println(findFirst(arr,0, 4));

        System.out.println(findIndex(arr,0,4,new ArrayList<>()));
        //System.out.println(list);

    }
}
