package irvine.oeis.a287;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A287316 Square array A(n,k) = (n!)^2 [x^n] BesselI(0, 2*sqrt(x))^k read by antidiagonals.
 * @author Gregory Morse
 */
public class A287316 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A287316() {
    this(false);
  }

  /**
   * Choose the scaling of the coefficients.
   * @param evenFactorial true to scale by (2n)!, false to scale by (n!)^2
   */
  protected A287316(final boolean evenFactorial) {
    super(new MemoryFunctionInt2<>() {
      private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
        @Override
        protected Z compute(final int n, final int k) {
          if (n == 0) {
            return Z.ONE;
          }
          if (k == 0) {
            return Z.ZERO;
          }
          Z sum = Z.ZERO;
          for (int j = 0; j <= n; ++j) {
            sum = sum.add(Binomial.binomial(n, j).square().multiply(get(j, k - 1)));
          }
          return sum;
        }
      };

      @Override
      protected Z compute(final int n, final int k) {
        final Z value = mCounts.get(n, k);
        return evenFactorial ? value.multiply(Binomial.binomial(2L * n, n)) : value;
      }
    });
  }
}
