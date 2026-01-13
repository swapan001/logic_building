package main.leetcode;

import java.util.Arrays;

public class TestExecute {
    static int arr[]={1,2,3,4,5};

    //brute-force
    private static int[] twoSum(int [] arr,int target){
        for(int i=0;i< arr.length;i++){
            for(int j=i+1;j< arr.length;j++){
                if(arr[i]+arr[j]==target){
                    return new int []{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }

    //optimal




    public static void main(String[] args) {

        System.out.println(Arrays.toString(twoSum(arr,8)));
    }
}
