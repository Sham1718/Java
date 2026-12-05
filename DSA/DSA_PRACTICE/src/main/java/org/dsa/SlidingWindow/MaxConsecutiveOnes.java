package org.dsa.SlidingWindow;

public class MaxConsecutiveOnes {

    public static int maxOnes(int[] arr,int k){
        int left =0;
        int best=0;
        int zeros=0;

        for (int i=0;i<arr.length;i++){
            if (arr[i]==0) zeros++;
            while(zeros>k){
                if (arr[left]==0)zeros--;
                left++;
            }
            best=Math.max(best,i-left+1);
        }
        return best;
    }

    public static void main(String[] args){
        int[] arr={1,1,1,0,0,0,1,1,1,1,0,0};
        int k=2;

        System.out.println(maxOnes(arr,k));

    }
}
