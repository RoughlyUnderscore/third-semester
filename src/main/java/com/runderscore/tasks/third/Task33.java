package com.runderscore.tasks.third;

public class Task33 {
  public double[] task(final int[] arrayA) {
    final int len = arrayA.length;
    final double[] arrayB = new double[len];

    for (int k = 0; k < len; k++) {
      arrayB[k] = avgFrom(arrayA, k, len - 1);
    }

    return arrayB;
  }

  private double avgFrom(final int[] array, final int from, final int to) {
    double sum = 0;
    int len = to - from + 1;
    for (int i = from; i <= to; i++) {
      sum += array[i];
    }

    return sum / len;
  }
}
