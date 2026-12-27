package irvine.oeis.a372;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A372550 Primes such that the next 10 prime gaps are all distinct.
 * @author Gregory Morse
 */
public class A372550 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    for (int k = 2; k <= 10; ++k) {
      for (int j = 1; j < k; ++j) {
        if (mDiffs[(mCix + k) & mMask] == mDiffs[(mCix + j) & mMask]) {
          return false;
        }
      }
    }
    return true;
  }
}
