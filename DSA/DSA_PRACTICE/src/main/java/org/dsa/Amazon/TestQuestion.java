package org.dsa.Amazon;

public class TestQuestion {

    public static long minCost(int[] arr){
        int n=arr.length;
        if (n<=1) return 0L;

        long minCost=Long.MAX_VALUE;
        int i=0;

        while(i<n){
            int l=i;
            int r=i;

            while(r+1<n&&arr[r+1]==arr[l]){
                r++;
            }
            if (l==0&&r==n-1){
                return 0L;
            }
            if(r>0){
                int val=arr[l];
                long LCost=(long)l*val;
                long RCost=(long)r*val;
                minCost=Math.min(minCost,LCost+RCost);
            }
            i=r+1;
        }
        return minCost;
    }

    public static void main(String[] args){
        int[] arr={5,2,4,4,1};
        System.out.println(minCost(arr));
    }
}
