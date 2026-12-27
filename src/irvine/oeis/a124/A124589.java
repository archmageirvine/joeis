package irvine.oeis.a124;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A124589 Primes p such that q-p &lt;= 4, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A124589 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A124589() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] <= 4;
  }
}
