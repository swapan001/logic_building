package main.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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

    private static int [] twoSumOptimal(int arr[],int target){
        Map<Integer,Integer> keyMap=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int key=target-arr[i];
            if(keyMap.containsKey(key)){
                return new int[]{keyMap.get(key),i};
            }else{
                keyMap.put(arr[i],i);
            }
        }
        return new int []{-1,-1};
    }




    public static void main(String[] args) {

//        System.out.println(Arrays.toString(twoSum(arr,8)));
        System.out.println(Arrays.toString(twoSumOptimal(arr,8)));
    }
}
