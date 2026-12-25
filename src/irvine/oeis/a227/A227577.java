package irvine.oeis.a227;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.EulerPolynomials;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A227577 Square array read by antidiagonals, A(n,k) the numerators of the elements of the difference table of the Euler polynomials evaluated at x=1, for n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A227577 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A227577() {
    super(new MemoryFunctionInt2<>() {
      private final MemoryFunctionInt2<Q> mDifferences = new MemoryFunctionInt2<>() {
        @Override
        protected Q compute(final int n, final int k) {
          if (n == 0) {
            return EulerPolynomials.eval(k, Q.ONE);
          }
          return k == 0 ? get(0, n).negate() : get(n - 1, k + 1).subtract(get(n - 1, k));
        }
      };

      @Override
      protected Z compute(final int n, final int k) {
        return mDifferences.get(k, n).num();
      }
    });
  }
}
