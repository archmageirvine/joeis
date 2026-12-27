package irvine.oeis.a400;

import java.util.BitSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400096 Numbers k such that the trajectory of k-&gt;ord(3,k) reaches 1 before reaching a number not coprime to 3. Here ord(b,k) is the multiplicative order of b modulo k.
 * @author Gregory Morse
 */
public class A400096 extends Sequence1 {

  private final int mBase;
  private final BitSet mGood = new BitSet();
  private int[] mFactor = new int[2];
  private int mN = 0;

  protected A400096(final int base) {
    mBase = base;
    mGood.set(1);
  }

  /** Construct the sequence. */
  public A400096() {
    this(3);
  }

  private void grow() {
    mFactor = new int[Math.multiplyExact(2, mFactor.length)];
    for (int p = 2; p * (long) p < mFactor.length; ++p) {
      if (mFactor[p] == 0) {
        for (long k = (long) p * p; k < mFactor.length; k += p) {
          mFactor[(int) k] = p;
        }
      }
    }
  }

  // Good moduli are closed under divisors and products: orders combine
  // by lcm, and lifting a prime power can only add that prime to the order.
  private boolean isGood(final int n) {
    final int f = mFactor[n];
    if (f != 0) {
      return mGood.get(f) && mGood.get(n / f);
    }
    // For a prime, test whether the order divides the good part of n - 1.
    int e = 1;
    int k = n - 1;
    while (k > 1) {
      final int p = mFactor[k] == 0 ? k : mFactor[k];
      if (mGood.get(p)) {
        e *= p;
      }
      k /= p;
    }
    return LongUtils.modPow(mBase, e, n) == 1;
  }

  @Override
  public Z next() {
    while (true) {
      if (++mN == mFactor.length) {
        grow();
      }
      if (mN == 1 || isGood(mN)) {
        mGood.set(mN);
        return Z.valueOf(mN);
      }
    }
  }
}
