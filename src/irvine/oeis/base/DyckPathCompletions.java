package irvine.oeis.base;

import irvine.math.z.Z;

/**
 * Counts of nonnegative paths from a given height back to the axis.
 * @author Gregory Morse
 */
public final class DyckPathCompletions {

  private DyckPathCompletions() { }

  /**
   * Sum the ballot numbers for paths with at most a given number of up steps.
   * @param height starting height
   * @param limit maximum number of up steps
   * @return cumulative count
   */
  public static Z count(final int height, final int limit) {
    Z sum = Z.ZERO;
    Z term = Z.ONE;
    for (long j = 0; j <= limit; ++j) {
      sum = sum.add(term);
      // Successive coefficients of C(x)^(height+1), with C the Catalan series.
      term = term.multiply(2 * j + height + 1).multiply(2 * j + height + 2).divide(j + 1).divide(j + height + 2);
    }
    return sum;
  }
}
