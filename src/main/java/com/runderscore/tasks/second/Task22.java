package com.runderscore.tasks.second;

import com.runderscore.utils.Factorial;

public class Task22 {
  public double task(final double x, final int n) {
    double result = 1 + x;

    for (int cur = 2; cur <= n; cur++) {
      result += (Math.pow(x, cur) / Factorial.INSTANCE.compute(cur).longValue());
    }

    return result;
  }
}
