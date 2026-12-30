package irvine.oeis.a384;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A384747 Triangle read by rows: T(n,k) is the number of rooted ordered trees with node weights summing to n, where the root has weight 0, non-root node weights are in {1,..,k}, and no nodes have the same weight as their parent node.
 * @author Gregory Morse
 */
public class A384747 extends Triangle {

  private final MemoryFunctionInt3<Z> mTrees = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int parent) {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int w = 1; w <= Math.min(n, k); ++w) {
        if (w != parent) {
          for (int i = 0; i <= n - w; ++i) {
            sum = sum.add(get(i, k, w).multiply(get(n - w - i, k, parent)));
          }
        }
      }
      return sum;
    }
  };

  @Override
  protected Z compute(final int n, final int k) {
    return mTrees.get(n, k, 0);
  }
}
