package com.runderscore.tasks.sixth;

public record TriangleSides(
  double a,
  double b,
  double c
) implements Input {
  public TriangleSides {
    if (a <= 0 || b <= 0 || c <= 0 ||
      !Double.isFinite(a) ||
      !Double.isFinite(b) ||
      !Double.isFinite(c) ||
      a + b <= c ||
      a + c <= b ||
      b + c <= a) {

      throw new IllegalArgumentException(
        "Invalid triangle sides."
      );
    }
  }

  @Override
  public int getInputCount() {
    return 3;
  }
}