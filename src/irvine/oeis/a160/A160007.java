package irvine.oeis.a160;

import irvine.oeis.DivisorSumFilter;

/**
 * A160007 Deficient numbers more than 1 unit away from their predecessors.
 * @author Gregory Morse
 */
public class A160007 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A160007() {
    super(Type.ORDINARY, 1);
  }

  private boolean mPrevious;

  @Override
  protected boolean accept(final long n, final long sum) {
    final boolean res = mPrevious && sum < 2 * n;
    mPrevious = sum >= 2 * n;
    return res;
  }
}
