package irvine.oeis.a095;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A095649 Primes p = p_(n+1) such that p_n + p_(n+2) = 2*p_(n+1) + 8.
 * @author Gregory Morse
 */
public class A095649 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A095649() {
    super(1, 2, 4);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 2) & mMask] - mDiffs[(mCix + 1) & mMask] == 8;
  }
}
