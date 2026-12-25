package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts slotted plane trees according to the depth of the first preorder leaf.
 * @author Gregory Morse
 */
public class FirstLeafDepthTriangle extends BaseTriangle {
  private final int mArity;
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int j = 0; j <= n - k; ++j) {
        total = total.add(get(n - 1 - j, k - 1).multiply(sideBranches(j)));
      }
      return total;
    }
  };

  /**
   * Choose the number of ordered child slots.
   * @param arity number of slots
   */
  protected FirstLeafDepthTriangle(final int arity) {
    super(1, 1, 1);
    mArity = arity;
  }

  private Z sideBranches(final int n) {
    if (n == 0) {
      return Z.valueOf(mArity);
    }
    Z total = Z.ZERO;
    for (int j = 1; j < mArity; ++j) {
      final long size = (long) mArity * n + j;
      total = total.add(Binomial.binomial(size, n).multiply(j).divide(size));
    }
    return total;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.get(n, k);
  }
}
