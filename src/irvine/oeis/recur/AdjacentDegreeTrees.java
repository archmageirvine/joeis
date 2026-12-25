package irvine.oeis.recur;

import irvine.math.MemoryFunctionInt2;
import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts unlabeled rooted trees with locally bounded changes in outdegree.
 * @author Gregory Morse
 */
public class AdjacentDegreeTrees extends Sequence0 {
  private final boolean mStrict;
  private int mN = -1;
  private final MemoryFunctionInt2<Z> mChildren = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int parent) {
      Z total = Z.ZERO;
      for (int k = Math.max(0, parent - 1); k <= Math.min(n - 1, parent + 1); ++k) {
        if (!mStrict || k != parent) {
          total = total.add(tree(n, k));
        }
      }
      return total;
    }
  };
  private final MemoryFunctionInt3<Z> mForests = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int parent) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      final long minimum = minimumSize(Math.max(0, parent - 1), n);
      if (minimum * k > n) {
        return Z.ZERO;
      }
      final int low = (int) minimum;
      Z total = Z.ZERO;
      // The multiset logarithmic derivative with respect to the component marker.
      for (int d = 1; d <= k; ++d) {
        final int top = (n - (k - d) * low) / d;
        for (int s = low; s <= top; ++s) {
          final Z choices = mChildren.get(s, parent);
          if (!choices.isZero()) {
            total = total.add(choices.multiply(get(n - d * s, k - d, parent)));
          }
        }
      }
      return total.divide(k);
    }
  };

  /**
   * Choose whether adjacent degrees must differ by one or may coincide.
   * @param strict forbid adjacent equal degrees when true
   */
  protected AdjacentDegreeTrees(final boolean strict) {
    mStrict = strict;
  }

  private static long minimumSize(final int degree, final int cap) {
    // At degree d each child has degree at least d-1.
    long minimum = 1;
    for (int k = 1; k <= degree && minimum <= cap; ++k) {
      minimum = 1 + k * minimum;
    }
    return minimum;
  }

  private Z tree(final int n, final int degree) {
    return minimumSize(degree, n) > n ? Z.ZERO : mForests.get(n - 1, degree, degree);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z total = Z.ZERO;
    for (int degree = 0; minimumSize(degree, mN) <= mN; ++degree) {
      total = total.add(tree(mN, degree));
    }
    return total;
  }
}
