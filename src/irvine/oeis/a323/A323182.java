package irvine.oeis.a323;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A323182 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where T(n,k) is Chebyshev polynomial of the second kind U_{n}(x), evaluated at x=k.
 * @author Gregory Morse
 */
public class A323182 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A323182() {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        return OrthogonalPolynomialValues.chebyshev(n, k, true);
      }
    });
  }
}
