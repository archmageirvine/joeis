package irvine.oeis.a240;

import irvine.oeis.DivisorSumFilter;

/**
 * A240073 Deficient numbers k for which sigma(k), the sum of divisors of k, reaches a new maximum.
 * @author Gregory Morse
 */
public class A240073 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A240073() {
    super(Type.ORDINARY, 1);
  }

  private long mMax = 0;

  @Override
  protected boolean accept(final long n, final long sum) {
    if (sum < 2 * n && sum > mMax) {
      mMax = sum;
      return true;
    }
    return false;
  }
}
