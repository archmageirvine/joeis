package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicIntArray;

/**
 * A401921 Position of the first occurrence of n in A342001.
 * @author Gregory Morse
 */
public class A401921 extends Sequence0 {

  private final DynamicIntArray mFirst = new DynamicIntArray();
  private int[] mFactor = new int[1];
  private int mN = -1;
  private int mK = 0;

  // A342001(k) = rad(k) * sum e/p over the prime powers p^e exactly dividing k.
  private int value(final int n) {
    int k = n;
    if (k >= mFactor.length) {
      mFactor = new int[Math.multiplyExact(k, 2)];
      for (int p = 2; p * (long) p < mFactor.length; ++p) {
        if (mFactor[p] == 0) {
          for (int j = p * p; j < mFactor.length; j += p) {
            mFactor[j] = p;
          }
        }
      }
    }
    long rad = 1;
    long sum = 0;
    while (k > 1) {
      final int p = mFactor[k] == 0 ? k : mFactor[k];
      int e = 0;
      do {
        ++e;
        k /= p;
      } while (k % p == 0);
      sum = sum * p + rad * e;
      rad *= p;
    }
    return Math.toIntExact(sum);
  }

  @Override
  public Z next() {
    ++mN;
    while (mFirst.get(mN) == 0) {
      final int v = value(++mK);
      if (mFirst.get(v) == 0) {
        mFirst.set(v, mK);
      }
    }
    return Z.valueOf(mFirst.get(mN));
  }
}
