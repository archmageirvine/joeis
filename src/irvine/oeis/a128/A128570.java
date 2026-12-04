package irvine.oeis.a128;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.RectangularArray;

/**
 * A128570 Rectangular table, read by antidiagonals, where the g.f. of row n, R(x,n), satisfies: R(x,n) = 1 + (n+1)*x*R(x,n+1)^2 for n&gt;=0.
 * @author Gregory Morse
 */
public class A128570 extends RectangularArray {

  private static final class Rows extends MemoryFunctionInt2<Z> {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return Z.ONE;
      }
      final int r = Math.incrementExact(n);
      Z sum = Z.ZERO;
      for (int j = 0; j < k / 2; ++j) {
        sum = sum.add(get(r, j).multiply(get(r, k - 1 - j)));
      }
      sum = sum.multiply2();
      if ((k & 1) != 0) {
        sum = sum.add(get(r, k / 2).square());
      }
      return sum.multiply(r);
    }
  }

  /** Construct the sequence. */
  public A128570() {
    super(new Rows()::get);
  }
}
