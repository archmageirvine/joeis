package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A370139 Primes p such that the sums of three, five, and seven consecutive primes starting with p are prime.
 * @author Gregory Morse
 */
public class A370139 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    Z sum = mTerms[mCix];
    for (int k = 1; k <= 5; k += 2) {
      sum = sum.add(mTerms[(mCix + k) & mMask]).add(mTerms[(mCix + k + 1) & mMask]);
      if (!sum.isProbablePrime()) {
        return false;
      }
    }
    return true;
  }
}
