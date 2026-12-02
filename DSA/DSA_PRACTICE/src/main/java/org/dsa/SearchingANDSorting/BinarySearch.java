package org.dsa.SearchingANDSorting;

public class BinarySearch {
    public static int search(int[] arr, int k){
        int l=0;
        int r=arr.length-1;
        while(l<=r){
            int mid =l+(r-l)/2;
          if (arr[mid]==k){
              return mid;
          }
          if (arr[mid]>k){
              r=mid-1;
          }else {
              l=mid+1;
          }
        }
        return -1;
    }

    public static int showFirstOcc(int[] arr ,int tar){
        int l=0;
        int r= arr.length-1;
        int first=0;
        int last=0;

        while(l<=r){
            int mid=l+(r-l)/2;
            if (arr[mid]==tar){
                first=mid;
                r=mid-1;
            } else if (arr[mid]<tar) {
                l=mid+1;
            }else {
                r=mid-1;
            }
        }
        return first;
    }

    public static int showLastOcc(int[] arr ,int tar){
        int l=0;
        int r= arr.length-1;
        int last=0;

        while(l<=r){
            int mid=l+(r-l)/2;
            if (arr[mid]==tar){
                last=mid;
                l=mid+1;
            } else if (arr[mid]<tar) {
                l=mid+1;
            }else {
                r=mid-1;
            }
        }
        return last;
    }

    public static void main(String[] args){
        int[] arr1={1,2,7,9,27,36,45,49,53,64,69,76,89,98};
        int k=49;

        int[] arr = {2, 4, 4, 4, 4,4, 6, 8, 10};
        int target = 4;

        System.out.println(showLastOcc(arr,target));
    }
}
