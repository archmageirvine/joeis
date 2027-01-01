package irvine.oeis.a340;

import irvine.oeis.DivisorSumFilter;

/**
 * A340109 Coreful 3-abundant numbers: numbers k such that csigma(k) &gt; 3*k, where csigma(k) is the sum of the coreful divisors of k (A057723).
 * @author Gregory Morse
 */
public class A340109 extends DivisorSumFilter {

  private static long corefulSum(final long p, final long e) {
    long sum = 0;
    for (long k = 0; k < e; ++k) {
      sum = Math.multiplyExact(p, sum + 1);
    }
    return sum;
  }

  /** Construct the sequence. */
  public A340109() {
    super(A340109::corefulSum, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 3 * n;
  }
}
