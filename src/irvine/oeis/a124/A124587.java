package irvine.oeis.a124;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A124587 Primes p such that q-p &gt;= 16, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A124587 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A124587() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] >= 16;
  }
}
