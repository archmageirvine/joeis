package irvine.oeis.a330;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.TreeSet;

/**
 * A330879 Numbers with a divisor pair (d,n/d) such that the smallest prime greater than d and n/d is the same.
 * @author Gregory Morse
 */
public class A330879 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mProducts = new TreeSet<>();
  private long mLower = 1;

  @Override
  public Z next() {
    while (mProducts.isEmpty() || Z.valueOf(mLower).square().compareTo(mProducts.first()) <= 0) {
      final long upper = mPrime.nextPrime(mLower);
      for (long u = mLower; u < upper; ++u) {
        for (long v = u; v < upper; ++v) {
          mProducts.add(Z.valueOf(u).multiply(v));
        }
      }
      mLower = upper;
    }
    return mProducts.pollFirst();
  }
}
