package com.shiva.practice.DifferentApproaches;

import java.util.Arrays;

public class SlidingWindow {

    public static void main(String[] args) {

        int[] a = {2, 9, 31, -4, 21, 7};
        int cSum = 0;
        int mSum = Integer.MIN_VALUE;
        int k = 3;

        //int mValue = maxValue(a,k,cSum,mSum);

        int mValue = maxSumSubArray(a,k,cSum,mSum);

        System.out.println("Elements in the Array:"+ Arrays.toString(a));
        System.out.println("Length is:"+ a.length);
        System.out.println("MaxValue is:"+ mValue);
    }

//    public static int maxValue(int [] a, int k, int cSum, int mSum) {
//        for (int i = 0; i < a.length - k; i++) {
//            for (int j = i; j < a.length-k; j+=3) {
//                cSum = cSum + a[j];
//                mSum = Math.max(mSum, cSum);
//            }
//        }
//        return mSum;
//    }

    static int maxSumSubArray(int[] a, int k, int cSum, int mSum) {
        for(int i=0;i<k;i++){
            cSum = cSum + a[i];
        }

        for(int i=k;i<a.length;i++){
            cSum =cSum - a[i-k] + a[i];
            mSum=Math.max(mSum,cSum);
        }
        return mSum;
    }
}
