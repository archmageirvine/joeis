package irvine.oeis.a301;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A301343 Regular triangle where T(n,k) is the number of planted achiral (or generalized Bethe) trees with n nodes and k leaves.
 * @author Gregory Morse
 */
public class A301343 extends BaseTriangle {
  private final MemoryFunctionInt2<Z> mBethe = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 1) {
        return Z.ONE;
      }
      if (k >= n) {
        return Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int d = 1; d <= k; ++d) {
        if (k % d == 0) {
          total = total.add(get(n - k, d));
        }
      }
      return total;
    }
  };

  /** Construct the sequence. */
  public A301343() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mBethe.get(n, k);
  }
}
