package irvine.oeis.a384;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A384685 Triangle read by rows: T(n,k) is the number of rooted ordered trees with node weights summing to n, where the root has weight 0, all internal nodes have weight 1, and leaf nodes have weights in {1,...,k}.
 * @author Gregory Morse
 */
public class A384685 extends Triangle {

  private final MemoryFunctionInt2<Z> mTrees = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      if (k == 0) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 0; j < n; ++j) {
        sum = sum.add(get(j, k).multiply(get(n - 1 - j, k)));
      }
      for (int j = 2; j <= Math.min(n, k); ++j) {
        sum = sum.add(get(n - j, k));
      }
      return sum;
    }
  };

  @Override
  protected Z compute(final int n, final int k) {
    return mTrees.get(n, k);
  }
}
