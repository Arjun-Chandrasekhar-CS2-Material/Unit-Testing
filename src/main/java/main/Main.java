package main;

import java.util.*;
import java.io.*;
import java.util.Arrays;

public class Main {

    public static double average1(int[] nums)
    {
        if(nums.length == 0)
        {
            return 0;
        }

        int total = 0;
        for(int num : nums)
        {
            total += num;
        }

        return total / nums.length;
    }

    public static double average2(int[] nums)
    {
        if(nums.length == 0)
        {
            return 0;
        }

        double total = 0;
        for(int i = 0; i < nums.length - 1; i++)
        {
            total += nums[i];
        }
        return total / nums.length;
    }

    public static double average3(int[] nums)
    {
        if(nums.length == 0)
        {
            return 0;
        }

        int total = 0;
        for(int num : nums)
        {
            total += num;
        }

        return (double) (total / nums.length);
    }

    public static double average4(int[] nums)
    {
        if(nums.length == 0)
        {
            return 0;
        }

        int total = 0;
        for(int num : nums)
        {
            total += num;
        }

        return (double) total / nums.length;
    }

    public static double average5(int[] nums)
    {
        if(nums.length == 0)
        {
            return 0;
        }

        int total = 0;
        for(int i = 1; i < nums.length; i++)
        {
            total += nums[i];
        }

        return (double) total / nums.length;
    }

    public static boolean isPrime1(int num)
    {
        if(num <= 1)
        {
            return false;
        }
        for(int i = 2; i < Math.sqrt(num); i++)
        {
            if(num % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    public static boolean isPrime2(int num)
    {
        if(num <= 1)
        {
            return false;
        }
        for(int i = 2; i <= Math.sqrt(num); i++)
        {
            if(num % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args)
    {
        int[] nums = new int[]{};
        System.out.println("average1(" + Arrays.toString(nums) + "): " + average1(nums));
        System.out.println("average2(" + Arrays.toString(nums) + "): " + average2(nums));
        System.out.println("average3(" + Arrays.toString(nums) + "): " + average3(nums));
        System.out.println("average4(" + Arrays.toString(nums) + "): " + average4(nums));
        System.out.println("average5(" + Arrays.toString(nums) + "): " + average5(nums));

        System.out.println("isPrime1(3): " + isPrime1(3));
        System.out.println("isPrime1(6): " + isPrime1(6));
        System.out.println("isPrime2(3): " + isPrime1(3));
        System.out.println("isPrime2(6): " + isPrime1(6));
    }
}
