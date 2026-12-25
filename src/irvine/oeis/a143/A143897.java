package irvine.oeis.a143;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A143897 Triangle read by rows: T(n,k) = number of AVL trees of height n with k (leaf-) nodes, n&gt;=0, fibonacci(n+2)&lt;=k&lt;=2^n.
 * @author Gregory Morse
 */
public class A143897 extends BaseTriangle {
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int h) {
      if (h == 0) {
        return n == 1 ? Z.ONE : Z.ZERO;
      }
      final int min = Functions.FIBONACCI.i(h + 1);
      final int max = maxLeaves(h - 1);
      Z total = Z.ZERO;
      for (int j = Math.max(min, n - max); j <= Math.min(max, n - min); ++j) {
        total = total.add(get(j, h - 1).multiply(get(n - j, h - 1)));
      }
      if (h > 1) {
        final int shorterMin = Functions.FIBONACCI.i(h);
        final int shorterMax = maxLeaves(h - 2);
        for (int j = Math.max(min, n - shorterMax); j <= Math.min(max, n - shorterMin); ++j) {
          total = total.add(get(j, h - 1).multiply(get(n - j, h - 2)).multiply2());
        }
      }
      return total;
    }
  };

  /** Construct the sequence. */
  public A143897() {
    super(0, 0, 0, h -> maxLeaves(h) - Functions.FIBONACCI.i(h + 2) + 1);
  }

  private static int maxLeaves(final int height) {
    return Z.ONE.shiftLeft(height).intValueExact();
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.get(k + Functions.FIBONACCI.i(n + 2), n);
  }
}
