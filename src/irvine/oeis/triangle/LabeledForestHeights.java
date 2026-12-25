package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts labeled rooted trees and forests with bounded or uniform leaf heights.
 * @author Gregory Morse
 */
public final class LabeledForestHeights {
  private final boolean mUniform;
  private final MemoryFunctionInt2<Z> mTrees = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int h) {
      if (h == 0) {
        return n == 1 ? Z.ONE : Z.ZERO;
      }
      if (mUniform && (h >= n || n == 1)) {
        return Z.ZERO;
      }
      return forest(n - 1, h - 1).multiply(n);
    }
  };
  private final MemoryFunctionInt2<Z> mForests = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int h) {
      if (n == 0) {
        return Z.ONE;
      }
      if (!mUniform && h >= n - 1) {
        return Z.valueOf(n + 1L).pow(n - 1);
      }
      Z total = Z.ZERO;
      for (int j = mUniform ? h + 1 : 1; j <= n; ++j) {
        total = total.add(Binomial.binomial(n - 1, j - 1).multiply(mTrees.get(j, h)).multiply(get(n - j, h)));
      }
      return total;
    }
  };

  /**
   * Choose the meaning of the height parameter.
   * @param uniform true to require all leaf heights to equal the indicated height
   */
  public LabeledForestHeights(final boolean uniform) {
    mUniform = uniform;
  }

  /**
   * Count rooted forests.
   * @param n number of labels
   * @param h leaf-height parameter
   * @return the count
   */
  public Z forest(final int n, final int h) {
    return mForests.get(n, h);
  }

  /**
   * Count rooted trees whose leaves all have the same height.
   * @param n number of labels
   * @return the count
   */
  public Z uniformTrees(final int n) {
    Z total = Z.ZERO;
    for (int h = 0; h < n; ++h) {
      total = total.add(mTrees.get(n, h));
    }
    return total;
  }
}
