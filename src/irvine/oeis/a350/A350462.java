package irvine.oeis.a350;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350462 Table read by rows, T(n, k) = Y(2*n, k, Z(2*n - k)) where Y are the partial Bell polynomials and Z(m) is the list [A126869(j), j = 1..2*(m+1)].
 * @author Gregory Morse
 */
public class A350462 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350462() {
    this(false);
  }

  /**
   * Choose the even block weights of the partial Bell polynomial.
   * @param shifted use the central binomial coefficient of order j-1 for blocks of size 2j
   */
  protected A350462(final boolean shifted) {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k == 0) {
          return n == 0 ? Z.ONE : Z.ZERO;
        }
        if (n < k) {
          return Z.ZERO;
        }
        Z sum = Z.ZERO;
        for (int j = 1; j <= n - k + 1; ++j) {
          final int r = shifted ? j - 1 : j;
          sum = sum.add(Binomial.binomial(2L * n - 1, 2L * j - 1)
            .multiply(Binomial.binomial(2L * r, r)).multiply(get(n - j, k - 1)));
        }
        return sum;
      }
    }::get);
  }
}
