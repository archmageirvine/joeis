package irvine.oeis.a274;

import irvine.oeis.DivisorSumFilter;

/**
 * A274849 Isolated deficient numbers.
 * @author Gregory Morse
 */
public class A274849 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A274849() {
    super(Type.ORDINARY, 1);
  }

  private boolean mPrevious;

  @Override
  protected boolean accept(final long n, final long sum) {
    final boolean res = mPrevious && sum < 2 * n && sigma(1) >= 2 * (n + 1);
    mPrevious = sum >= 2 * n;
    return res;
  }
}
