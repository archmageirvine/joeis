package irvine.oeis.a332;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A332979 Largest integer m satisfying Omega(m) + pi(gpf(m)) - [m&lt;&gt;1] = n.
 * @author Gregory Morse
 */
public class A332979 extends Sequence0 {

  private final boolean mPositions;
  private final Fast mPrime = new Fast();
  private final List<Z> mPrimes = new ArrayList<>();
  private final List<Integer> mUpperBits = new ArrayList<>();
  private int mN = -1;
  private int mWinner = 1;

  /**
   * Construct the row maxima or their original positions.
   * @param positions whether to return positions
   */
  protected A332979(final boolean positions) {
    mPositions = positions;
  }

  /** Construct the sequence. */
  public A332979() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z p = mPrimes.isEmpty() ? Z.TWO : mPrime.nextPrime(mPrimes.get(mPrimes.size() - 1));
    mPrimes.add(p);
    mUpperBits.add(p.pow(64).bitLength());
    Z best = mPrimes.get(mWinner - 1).pow(mN - mWinner + 1);
    // Relative to the previous winner, the power of any smaller prime can only lose ground.
    for (int k = mWinner + 1; k <= mN; ++k) {
      final int exponent = mN - k + 1;
      // This bound follows from p^64 < 2^bitLength(p^64).
      final long bits = ((long) exponent * mUpperBits.get(k - 1) + 63) / 64;
      if (bits >= best.bitLength()) {
        final Z value = mPrimes.get(k - 1).pow(exponent);
        if (value.compareTo(best) > 0) {
          best = value;
          mWinner = k;
        }
      }
    }
    return mPositions ? Z.ONE.shiftLeft(mN).subtract(Z.ONE.shiftLeft(mWinner - 1)).add(1) : best;
  }
}
