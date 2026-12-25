package irvine.oeis.recur;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Sums heights of unlabeled rooted identity trees.
 * @author Gregory Morse
 */
public class IdentityTreeHeightSum extends Sequence0 {
  private int mN = -1;
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int h) {
      if (n == 1) {
        return Z.ONE;
      }
      if (h == 0) {
        return Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int j = 1; j < n; ++j) {
        total = total.add(mLog.get(j, h - 1).multiply(count(n - j, h)));
      }
      return total.divide(n - 1);
    }
  };
  private final MemoryFunctionInt2<Z> mLog = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int h) {
      Z total = Z.ZERO;
      // Logarithmic derivative of the set of allowable child trees.
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          final long weight = ((n / d) & 1) == 1 ? d : -d;
          total = total.add(count(d, h).multiply(weight));
        }
      }
      return total;
    }
  };

  private Z count(final int n, final int h) {
    return mCounts.get(n, Math.min(n - 1, h));
  }

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.ZERO;
    }
    final Z all = count(mN, mN - 1);
    Z total = Z.ZERO;
    for (int h = 0; h < mN - 1; ++h) {
      total = total.add(all.subtract(count(mN, h)));
    }
    return total;
  }
}
