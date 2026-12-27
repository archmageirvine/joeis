package irvine.oeis.a248;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A248199 Initial primes of sets of 8 consecutive primes all different by modulo 30.
 * @author Gregory Morse
 */
public class A248199 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    int mask = 0;
    for (int k = 0; k < 8; ++k) {
      final int bit = 1 << mTerms[(mCix + k) & mMask].mod(30);
      if ((mask & bit) != 0) {
        return false;
      }
      mask |= bit;
    }
    return true;
  }
}
