package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicIntArray;

/**
 * A402740 Minimum value of (number of 1's) - (number of multiplication signs) over all expressions for n built from 1's using + and *.
 * @author Sean A. Irvine
 */
public class A402740 extends Sequence1 {

  private final LongDynamicIntArray mA = new LongDynamicIntArray();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN == 1) {
      mA.set(1, 1);
      return Z.ONE;
    }
    int b = mA.get(mN - 1) + 1;
    // Minimise over proper factorisations n = d * (n/d).
    for (long d = 2; d * d <= mN; ++d) {
      if (mN % d == 0) {
        b = Math.min(b, mA.get(d) + mA.get(mN / d) - 1);
      }
    }
    // Minimise over additive splits n = k + (n-k).
    for (int k = 2; k <= mN / 2; ++k) {
      if (b < Long.SIZE && (long) k * mN >= (1L << (b - 1))) {
        break;
      }
      b = Math.min(b, mA.get(k) + mA.get(mN - k));
    }
    mA.set(mN, b);
    return Z.valueOf(b);
  }
}
