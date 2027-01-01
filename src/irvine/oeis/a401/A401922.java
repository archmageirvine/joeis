package irvine.oeis.a401;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A401922 Position of the first occurrence of n in A342002.
 * @author Gregory Morse
 */
public class A401922 extends Sequence0 {

  private final List<Z> mPrimes = new ArrayList<>();
  private final List<Z> mWeights = new ArrayList<>();
  private final List<Integer> mSupport = new ArrayList<>();
  private Z mN = Z.NEG_ONE;
  private Z mBest;

  // For a fixed support, n = sum d(p) * D/p determines each nonzero digit modulo p.
  private void search(final int start, final Z den, final Z lower) {
    for (int k = start; k < mPrimes.size(); ++k) {
      final Z p = mPrimes.get(k);
      final Z bound = lower.multiply(p).add(den);
      if (bound.compareTo(mN) > 0 || mWeights.get(k).compareTo(mBest) >= 0) {
        break;
      }
      if (!mN.mod(p).isZero()) {
        final Z d = den.multiply(p);
        mSupport.add(k);
        Z sum = Z.ZERO;
        Z index = Z.ZERO;
        for (final int i : mSupport) {
          final Z q = mPrimes.get(i);
          final Z w = d.divide(q);
          final Z digit = w.modInverse(q).multiply(mN).mod(q);
          sum = sum.add(w.multiply(digit));
          index = index.add(mWeights.get(i).multiply(digit));
        }
        if (sum.equals(mN)) {
          mBest = mBest.min(index);
        }
        search(k + 1, d, bound);
        mSupport.remove(mSupport.size() - 1);
      }
    }
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isZero()) {
      return Z.ZERO;
    }
    // A single digit n at the first prime greater than n gives an upper bound.
    while (mPrimes.isEmpty() || mPrimes.get(mPrimes.size() - 1).compareTo(mN) <= 0) {
      final int i = mPrimes.size();
      mWeights.add(i == 0 ? Z.ONE : mWeights.get(i - 1).multiply(mPrimes.get(i - 1)));
      mPrimes.add(Functions.PRIME.z(i + 1));
    }
    mBest = mWeights.get(mWeights.size() - 1).multiply(mN);
    search(0, Z.ONE, Z.ZERO);
    return mBest;
  }
}
