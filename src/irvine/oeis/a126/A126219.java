package irvine.oeis.a126;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A126219 Triangle read by rows: T(n,k) is the number of binary trees (i.e., a rooted tree where each vertex has either 0, 1, or 2 children; and, when only one child is present, it is either a right child or a left child) with n edges and k pairs of adjacent vertices of outdegree 2.
 * @author Gregory Morse
 */
public class A126219 extends BaseTriangle {
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int two) {
      if (n < 1 || k < 0) {
        return Z.ZERO;
      }
      if (two == 0) {
        return n == 1 ? (k == 0 ? Z.ONE : Z.ZERO) : get(n - 1, k, 0).add(get(n - 1, k, 1)).multiply2();
      }
      Z total = Z.ZERO;
      for (int j = 1; j < n - 1; ++j) {
        for (int l = 0; l <= 1; ++l) {
          for (int r = 0; r <= 1; ++r) {
            for (int b = 0; b <= k - l - r; ++b) {
              total = total.add(get(j, b, l).multiply(get(n - 1 - j, k - l - r - b, r)));
            }
          }
        }
      }
      return total;
    }
  };

  /** Construct the sequence. */
  public A126219() {
    super(0, 0, 0, n -> Math.max(1, n / 2));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.get(n + 1, k, 0).add(mCounts.get(n + 1, k, 1));
  }
}
