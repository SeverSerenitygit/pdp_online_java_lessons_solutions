package Lesson7;

import java.util.Arrays;

class Lesson7SecondPart {
    public static int biggestInt(int[] nums) {
        int biggest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > biggest) {
                biggest = nums[i];
            }
        }
        return biggest;
    }

    public static int smallestInt(int[] nums) {
        int smallest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < smallest) {
                smallest = nums[i];
            }
        }
        return smallest;
    }

    public static int lastLocalMaximum(int[] nums) {
        int lastLocalMaximum = 0;
        for (int i = nums.length - 1; i > 0; i--) {
            if (i - 2 >= 0) {
                if (nums[i] < nums[i-1] && nums[i-1] > nums[i-2]) {
                    return i-1;
                }
            }
        }
        return -1;
    }

    public static int[] unique(int[] nums) {
        int[] uniqueTemp = new int[nums.length];
        int uniqueCounter = 0;

        for (int i = 0; i < nums.length; i++) {
            boolean alreadyExist = false;
            for (int j = 0; j < uniqueCounter; j++) {
                if (uniqueTemp[j] == nums[i]) {
                    alreadyExist = true;
                }
            }

            if (!alreadyExist) {
                uniqueTemp[uniqueCounter] = nums[i];
                uniqueCounter++;
            }
        }
        int[] unique = new int[uniqueCounter];
        unique = Arrays.copyOfRange(uniqueTemp, 0, uniqueCounter);
        return unique;
    }

    public static void main(String[] args) {
        // using the find the biggest number feature
        int[] original = {5, 2, 1, 7, 21, 6, 0, -1, 6};
        int biggest = biggestInt(original);
        System.out.println(biggest);

        // using the find the smallest number feature
        int smallest = smallestInt(original);
        System.out.println(smallest);

        // using the last local maximum feature
        int lastLocalMaximum = lastLocalMaximum(original);
        System.out.println(lastLocalMaximum);

        // using the unique feature
        int[] unique = unique(original);
        System.out.println(Arrays.toString(unique));
    }
}
