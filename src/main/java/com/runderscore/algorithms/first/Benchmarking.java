package com.runderscore.algorithms.first;

import java.util.*;

public class Benchmarking {
  private final int STARTING_SIZE = 5_000;
  private final int MIN = 1;
  private final int MAX = Integer.MAX_VALUE >> 1;
  private final int ITERATIONS = 101;

  private final Random random = new Random();

  private final ArraysBuiltinSorter<Integer> arrays = new ArraysBuiltinSorter<>();
  private final BubbleSorter<Integer> bubble = new BubbleSorter<>();
  private final CollectionsBuiltinSorter<Integer> coll = new CollectionsBuiltinSorter<>();
  private final MergeSorter<Integer> merge = new MergeSorter<>();

  public void benchmark() {
    final StringBuilder builder = new StringBuilder("iteration;size;arrays;bubble;collections;merge\n");
    final long start = System.nanoTime();

    for (int iteration = 1; iteration <= ITERATIONS; iteration++) {
      final long startGenMillis = System.nanoTime();
      final int size = STARTING_SIZE + 100 * (iteration - 1);

      final List<Integer> list = new ArrayList<>(size);
      final Integer[] array = new Integer[size];

      for (int j = 0; j < size; j++) {
        final int number = random.nextInt(MAX - MIN + 1) + MIN;
        list.add(number);
        array[j] = number;
      }

      final long genMillis = System.nanoTime() - startGenMillis;
      System.out.printf("Iteration %d. Generated %d random numbers in %d ns\n", iteration, size, genMillis);

      // arrays sorter
      final Integer[] arrCopy1 = array.clone();
      final long startArraysSorter = System.nanoTime();
      arrays.sort(arrCopy1);
      final long endArraysSorter = System.nanoTime() - startArraysSorter;
      System.out.printf("- Arrays#sort finished in %d ns\n", endArraysSorter);

      // bubble sorter
      final Integer[] arrCopy2 = array.clone();
      final long startBubbleSorter = System.nanoTime();
      bubble.sort(arrCopy2);
      final long endBubbleSorter = System.nanoTime() - startBubbleSorter;
      System.out.printf("- Bubble sort finished in %d ns\n", endBubbleSorter);

      // collections sorter
      final List<Integer> listCopy1 = new ArrayList<>(list);
      final long startCollSorter = System.nanoTime();
      coll.sort(listCopy1);
      final long endCollSorter = System.nanoTime() - startCollSorter;
      System.out.printf("- Collections#sort finished in %d ns\n", endCollSorter);

      // merge sorter
      final Integer[] arrCopy3 = array.clone();
      final long startMergeSorter = System.nanoTime();
      merge.sort(arrCopy3);
      final long endMergeSorter = System.nanoTime() - startMergeSorter;
      System.out.printf("- Merge sort finished in %d ns\n", endMergeSorter);

      builder.append("%d;%d;%d;%d;%d;%d\n".formatted(
        iteration, size, endArraysSorter, endBubbleSorter, endCollSorter, endMergeSorter)
      );
    }

    final long end = System.nanoTime() - start;
    System.out.printf("All iterations finished in %d ns | Result:\n", end);
    System.out.println(builder);
  }
}
