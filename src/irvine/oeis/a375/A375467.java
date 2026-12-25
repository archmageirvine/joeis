package irvine.oeis.a375;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;
import irvine.oeis.triangle.Triangle;

/**
 * A375467 Triangle read by rows: number of unlabeled rooted trees with n vertices where the level of a vertex is bounded by k.
 * @author Gregory Morse
 */
public class A375467 extends Triangle {
  private final A000081 mUnrestricted = new A000081();
  private final MemoryFunctionInt2<Z> mHeights = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0 || k == 0) {
        return Z.ZERO;
      }
      if (k >= n) {
        return mUnrestricted.a(n);
      }
      if (k == 1) {
        return Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int j = 1; j < n; ++j) {
        total = total.add(get(j, k).multiply(mWeighted.get(n - j, k - 1)));
      }
      return total.divide(n - 1);
    }
  };
  private final MemoryFunctionInt2<Z> mWeighted = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      Z total = Z.ZERO;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          total = total.add(mHeights.get(d, k).multiply(d));
        }
      }
      return total;
    }
  };

  @Override
  protected Z compute(final int n, final int k) {
    return mHeights.get(n, k);
  }
}
