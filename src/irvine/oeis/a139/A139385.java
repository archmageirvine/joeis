package irvine.oeis.a139;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A139385 Primes p such that p, p+4 and p+12 are consecutive primes.
 * @author Gregory Morse
 */
public class A139385 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A139385() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] == 4 && mDiffs[(mCix + 2) & mMask] == 8;
  }
}
