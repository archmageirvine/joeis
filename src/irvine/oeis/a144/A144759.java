package irvine.oeis.a144;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A144759 Primes the squares of which are Fibbinary numbers (A003714).
 * @author Gregory Morse
 */
public class A144759 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mN = Z.ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    while (true) {
      final Z square = mN.square();
      final int bits = square.and(square.divide2()).bitLength();
      if (bits == 0) {
        if (mPrime.isPrime(mN)) {
          return mN;
        }
        mN = mN.add(1);
      } else {
        // Skip all squares retaining the highest pair of adjacent ones.
        final Z end = square.shiftRight(bits).add(1).shiftLeft(bits).subtract(1);
        mN = end.sqrt().add(1);
      }
    }
  }
}
