package irvine.oeis.a347;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A347928 Triangle read by rows, T(n, k) are the coefficients of the scaled Mandelbrot-Larsen polynomials P(n, x) = 2^(2*n-1)*M(n, x), where M(n, x) are the Mandelbrot-Larsen polynomials; for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A347928 extends LambdaTriangle {

  private static final class Coefficients extends MemoryFunctionInt2<Z> {
    @Override
    protected Z compute(final int n, final int k) {
      if (n <= 1) {
        return k == 1 ? Z.ONE : Z.ZERO;
      }
      // Scaling removes the factor 1/2 in the convolution.
      Z sum = (n & 1) == 0 ? get(n / 2, k).shiftLeft(n - 1) : Z.ZERO;
      for (int i = 1; i < n; ++i) {
        for (int j = Math.max(1, k - (n - i)); j <= Math.min(k - 1, i); ++j) {
          sum = sum.add(get(i, j).multiply(get(n - i, k - j)));
        }
      }
      return sum;
    }
  }

  /** Construct the sequence. */
  public A347928() {
    super(0, new Coefficients()::get);
  }
}
