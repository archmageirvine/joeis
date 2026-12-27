package irvine.oeis.a095;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A095672 Primes p = p_(n+1) such that p_n + p_(n+2) = 2*p_(n+1) + 4.
 * @author Gregory Morse
 */
public class A095672 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A095672() {
    super(1, 2, 4);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 2) & mMask] - mDiffs[(mCix + 1) & mMask] == 4;
  }
}
