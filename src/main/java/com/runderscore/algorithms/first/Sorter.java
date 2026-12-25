package com.runderscore.algorithms.first;

import java.util.Collection;

public interface Sorter<T> {
  void sort(final Collection<T> coll) throws UnsupportedOperationException;
  void sort(final T[] arr) throws UnsupportedOperationException;
}
