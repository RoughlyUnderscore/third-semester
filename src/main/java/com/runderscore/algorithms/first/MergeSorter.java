package com.runderscore.algorithms.first;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class MergeSorter<T extends Comparable<T>> implements Sorter<T> {
  @Override
  public void sort(Collection<T> coll) throws UnsupportedOperationException {
    throw new UnsupportedOperationException();
  }

  @Override
  public void sort(T[] arr) throws UnsupportedOperationException {
    if (arr.length <= 1) return;
    final int mid = arr.length / 2;

    final T[] left = Arrays.copyOfRange(arr, 0, mid);
    final T[] right = Arrays.copyOfRange(arr, mid, arr.length);

    sort(left);
    sort(right);

    int i = 0, j = 0, k = 0;
    while (i < left.length && j < right.length) {
      if (left[i].compareTo(right[j]) <= 0) {
        arr[k++] = left[i++];
      } else {
        arr[k++] = right[j++];
      }
    }

    while (i < left.length) arr[k++] = left[i++];
    while (j < right.length) arr[k++] = right[j++];
  }
}
