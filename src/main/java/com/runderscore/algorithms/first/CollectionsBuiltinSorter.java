package com.runderscore.algorithms.first;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CollectionsBuiltinSorter<T extends Comparable<T>> implements Sorter<T> {
  @Override
  public void sort(Collection<T> coll) throws UnsupportedOperationException {
    if (!(coll instanceof List<T> list)) throw new UnsupportedOperationException();
    Collections.sort(list);
  }

  @Override
  public void sort(T[] arr) throws UnsupportedOperationException {
    throw new UnsupportedOperationException();
  }
}
