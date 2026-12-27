package irvine.oeis.a124;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A124591 Primes p such that q-p &lt;= 8, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A124591 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A124591() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] <= 8;
  }
}
