package irvine.oeis.a337;

import java.util.BitSet;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A337933 Numbers that are the sum of two abundant numbers in exactly one way.
 * @author Gregory Morse
 */
public class A337933 extends Sequence1 {

  // For odd n above 2*88*945 use 88*i and 88*(i+945), choosing 1 <= i <= 945
  // with 88*i congruent to n modulo 945. The remainders are abundant.
  // For even n, multiples of 6 paired with 12, 18, 20, 80, 40 or 100 suffice.
  private static final int LIMIT = 2 * 88 * 945;
  private final BitSet mAbundant = new BitSet();
  private int mN = 0;

  @Override
  public Z next() {
    if (mN == 0) {
      final SegmentedMultiplicativeSieve sieve = SegmentedMultiplicativeSieve.sigma(LIMIT);
      sieve.sieve(1, 1);
      for (int k = 1; k <= LIMIT; ++k) {
        if (sieve.value(k - 1) > 2L * k) {
          mAbundant.set(k);
        }
      }
    }
    while (mN < LIMIT) {
      ++mN;
      int count = 0;
      for (int k = mAbundant.nextSetBit(1); k >= 0 && k <= mN / 2; k = mAbundant.nextSetBit(k + 1)) {
        if (mAbundant.get(mN - k) && ++count > 1) {
          break;
        }
      }
      if (count == 1) {
        return Z.valueOf(mN);
      }
    }
    return null;
  }
}
