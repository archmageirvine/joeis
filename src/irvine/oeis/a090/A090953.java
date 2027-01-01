package irvine.oeis.a090;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A090953 Lesser of the first pair of three successive prime pairs (no isolated primes occur in between). Least of the six successive primes which are member of prime pairs.
 * @author Gregory Morse
 */
public class A090953 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A090953() {
    super(0, 1, 8);
  }

  @Override
  protected boolean condition() {
    if (mDiffs[(mCix + 1) & mMask] != 2) {
      return false;
    }
    int pairs = 1;
    for (int k = 2; k <= 5; ++k) {
      if (mDiffs[(mCix + k) & mMask] == 2) {
        ++pairs;
      }
    }
    return pairs >= 3;
  }
}
