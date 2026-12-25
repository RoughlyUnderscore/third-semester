package com.runderscore.algorithms.first;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class BubbleSorter<T extends Comparable<T>> implements Sorter<T> {
  @Override
  public void sort(T[] arr) throws UnsupportedOperationException {
    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
        if (arr[i].compareTo(arr[j]) > 0) {
          final T temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
        }
      }
    }
  }

  @Override
  public void sort(Collection<T> coll) throws UnsupportedOperationException {
    final List<T> list = new ArrayList<>(coll);

    for (int i = 0; i < list.size(); i++) {
      for (int j = i + 1; j < list.size(); j++) {
        if (list.get(i).compareTo(list.get(j)) > 0) {
          final T temp = list.get(i);
          list.set(i, list.get(j));
          list.set(j, temp);
        }
      }
    }
  }
}
