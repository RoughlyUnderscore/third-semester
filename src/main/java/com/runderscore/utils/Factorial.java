package com.runderscore.utils;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public final class Factorial {
  private final Map<BigInteger, BigInteger> memoization = new HashMap<>();

  private Factorial() {
    memoization.put(BigInteger.valueOf(0), BigInteger.valueOf(1));
    memoization.put(BigInteger.valueOf(1), BigInteger.valueOf(1));
  }

  public static final Factorial INSTANCE = new Factorial();

  public BigInteger compute(final BigInteger n) {
    if (n.signum() < 0) {
      throw new IllegalArgumentException("n cannot be negative");
    }

    return memoization.computeIfAbsent(
      n,
      k -> k.multiply(this.compute(k.subtract(BigInteger.ONE)))
    );
  }

  public BigInteger compute(final int n) {
    return this.compute(BigInteger.valueOf(n));
  }

  public BigInteger compute(final long n) {
    return this.compute(BigInteger.valueOf(n));
  }
}
