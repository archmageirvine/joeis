package irvine.oeis.a160;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A160370 Smaller member p of a pair (p,p+6) of consecutive primes in different centuries.
 * @author Gregory Morse
 */
public class A160370 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] == 6 && mTerms[mCix].mod(100) >= 94;
  }
}
