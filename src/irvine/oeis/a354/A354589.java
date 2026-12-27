package irvine.oeis.a354;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A354589 Primes p starting a sequence of 4 consecutive primes whose final digits are 1,3,7,9 (in any order).
 * @author Gregory Morse
 */
public class A354589 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A354589() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    int mask = 0;
    for (int k = 0; k < 4; ++k) {
      mask |= 1 << mTerms[(mCix + k) & mMask].mod(10);
    }
    return mask == ((1 << 1) | (1 << 3) | (1 << 7) | (1 << 9));
  }
}
