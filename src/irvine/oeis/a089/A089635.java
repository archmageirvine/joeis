package irvine.oeis.a089;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A089635 Smallest member of a pair of consecutive twin prime pairs that have three primes between them.
 * @author Gregory Morse
 */
public class A089635 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A089635() {
    super(3, 1, 8);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] == 2 && mDiffs[(mCix + 6) & mMask] == 2
      && mDiffs[(mCix + 3) & mMask] != 2 && mDiffs[(mCix + 4) & mMask] != 2;
  }
}
