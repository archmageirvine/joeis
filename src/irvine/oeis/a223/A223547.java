package irvine.oeis.a223;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A223547 G.f.: A(x) = Sum_{n&gt;=0} x^n / (1 - x^n - x^(2*n))^n.
 * @author Gregory Morse
 */
public class A223547 extends Sequence0 {

  private final MemoryFunctionInt2<Z> mCoefficients = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int k, final int n) {
      if (n <= 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      // (1-z-z^2) B'(z) = k (1+2*z) B(z) for B(z) = (1-z-z^2)^(-k).
      return get(k, n - 1).multiply((long) k + n - 1)
        .add(get(k, n - 2).multiply(2L * k + n - 2)).divide(n);
    }
  };
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int d = 1; d <= mN / d; ++d) {
      if (mN % d == 0) {
        final int q = mN / d;
        sum = sum.add(mCoefficients.get(d, q - 1));
        if (d != q) {
          sum = sum.add(mCoefficients.get(q, d - 1));
        }
      }
    }
    return sum;
  }
}
