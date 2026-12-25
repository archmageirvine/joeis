package irvine.oeis.recur;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts unordered rooted trees by the sum of their vertex depths.
 * @author Gregory Morse
 */
public class DepthWeightedRootedTrees extends Sequence0 {
  private final int mRootLevel;
  private int mN = -1;
  private final MemoryFunctionInt2<Z> mLog = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int level, final int n) {
      Z total = Z.ZERO;
      for (int d = level + 1; d <= n; ++d) {
        if (n % d == 0) {
          total = total.add(tree(level + 1, d).multiply(d));
        }
      }
      return total;
    }
  };
  private final MemoryFunctionInt2<Z> mForests = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int level, final int n) {
      if (n == 0) {
        return Z.ONE;
      }
      Z total = Z.ZERO;
      for (int j = level + 1; j <= n; ++j) {
        final Z next = get(level, n - j);
        if (!next.isZero()) {
          total = total.add(mLog.get(level, j).multiply(next));
        }
      }
      return total.divide(n);
    }
  };

  /**
   * Choose the depth assigned to the root.
   * @param rootLevel root depth (zero or one)
   */
  protected DepthWeightedRootedTrees(final int rootLevel) {
    mRootLevel = rootLevel;
  }

  private Z tree(final int level, final int n) {
    return n < level ? Z.ZERO : mForests.get(level, n - level);
  }

  @Override
  public Z next() {
    return tree(mRootLevel, ++mN);
  }
}
