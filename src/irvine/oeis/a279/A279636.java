package irvine.oeis.a279;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A279636 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the exponential transform of the k-th powers.
 * @author Gregory Morse
 */
public class A279636 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A279636() {
    super(0, new MemoryFunctionInt2<Z>() {
      private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
        @Override
        protected Z compute(final int n, final int k) {
          if (n == 0) {
            return Z.ONE;
          }
          Z sum = Z.ZERO;
          for (int j = 1; j <= n; ++j) {
            sum = sum.add(Z.valueOf(j).pow(k).multiply(Binomial.binomial(n - 1, j - 1).multiply(get(n - j, k))));
          }
          return sum;
        }
      };

      @Override
      protected Z compute(final int n, final int k) {
        return mCounts.get(n, k);
      }
    });
  }
}
