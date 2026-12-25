package irvine.oeis.a218;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A218666 Triangular array read by rows: T(n,k) is the number of unlabeled rooted trees with n nodes in which the largest subtree (of the root) has exactly k nodes; n&gt;=2, 1&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A218666 extends BaseTriangle {
  private final A000081 mTrees = new A000081();
  private final MemoryFunctionInt2<Z> mForest = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      if (k == 0) {
        return Z.ZERO;
      }
      if (k > n) {
        return get(n, n);
      }
      Z total = Z.ZERO;
      final Z types = mTrees.a(k).subtract(1);
      for (int j = 0; j <= n / k; ++j) {
        total = total.add(Binomial.binomial(types.add(j), j).multiply(get(n - j * k, k - 1)));
      }
      return total;
    }
  };

  /** Construct the sequence. */
  public A218666() {
    super(2, 2, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mForest.get(n - 1, k).subtract(mForest.get(n - 1, k - 1));
  }
}
