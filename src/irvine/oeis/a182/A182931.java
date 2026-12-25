package irvine.oeis.a182;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A182931 Generalized Bell numbers; square array read by ascending antidiagonals, A(n, k) for n &gt;= 0 and k &gt;= 1.
 * @author Gregory Morse
 */
public class A182931 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A182931() {
    super(1, new MemoryFunctionInt2<Z>() {
      private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
        @Override
        protected Z compute(final int n, final int k) {
          if (n == 0) {
            return Z.ONE;
          }
          Z sum = Z.ZERO;
          for (int j = k; j <= n; ++j) {
            sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(get(n - j, k)));
          }
          return sum;
        }
      };

      @Override
      protected Z compute(final int n, final int k) {
        return mCounts.get(k - 1, n);
      }
    });
  }
}
