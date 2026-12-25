package com.runderscore.algorithms.first;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

public class ArraysBuiltinSorter<T extends Comparable<T>> implements Sorter<T> {
  @Override
  public void sort(T[] arr) {
    Arrays.sort(arr);
  }

  @Override
  public void sort(Collection<T> coll) {
    throw new UnsupportedOperationException();
  }
}
