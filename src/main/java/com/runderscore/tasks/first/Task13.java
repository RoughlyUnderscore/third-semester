package com.runderscore.tasks.first;

import java.util.Arrays;

public class Task13 {
  public void task() {
    final int[] nums = { 3, 6, -7, 0, 1, -5 };
    int countPos = 0;
    int countNeg = 0;

    for (final int num : nums) {
      if (num > 0) countPos++;
      if (num < 0) countNeg++;
    }

    IO.println("В наборе %s: %d положительных чисел, %d отрицательных".formatted(
      Arrays.toString(nums), countPos, countNeg)
    );
  }
}
