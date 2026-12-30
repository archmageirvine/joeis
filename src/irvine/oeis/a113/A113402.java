package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A113402 Algebraic degree of cos(Pi/n) for constructible n-gons (A003401).
 * @author Gregory Morse
 */
public class A113402 extends Sequence1 {

  private int mK = -1;
  private int mMask = 0;
  private long mCount = 0;
  private long mRemaining = 0;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      ++mK;
      // The odd part is a product of distinct Fermat primes. Its binary
      // logarithm rounded down is the sum of their exponents 1, 2, 4, ...
      if (Integer.bitCount(mK) == 1) {
        final Z t = Z.ONE.shiftLeft(mK);
        if (mK == 1 || Z.THREE.modPow(t.divide2(), t.add(1)).equals(t)) {
          mMask |= mK;
        }
      }
      if ((mK & ~mMask) == 0) {
        ++mCount;
      }
      mRemaining = mCount;
    }
    --mRemaining;
    // For 2^k <= n < 2^(k+1), phi(2n) = 2^k.
    return Z.ONE.shiftLeft(Math.max(0, mK - 1));
  }
}
