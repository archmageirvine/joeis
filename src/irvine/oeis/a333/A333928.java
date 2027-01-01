package irvine.oeis.a333;

import irvine.oeis.DivisorSumFilter;

/**
 * A333928 Recursive abundant numbers: numbers k such that A333926(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A333928 extends DivisorSumFilter {

  private static long recursiveSum(final long p, final long e) {
    long sum = 1;
    long power = 1;
    for (int j = 1; j <= e; ++j) {
      power = Math.multiplyExact(power, p);
      if (A333926.isRecursiveDivisor(e, j)) {
        sum = Math.addExact(sum, power);
      }
    }
    return sum;
  }

  /**
   * Construct the sequence.
   * @param step one for all integers, two for odd integers
   */
  protected A333928(final int step) {
    super(A333928::recursiveSum, step);
  }

  /** Construct the sequence. */
  public A333928() {
    this(1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n;
  }
}
