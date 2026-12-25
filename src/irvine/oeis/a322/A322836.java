package irvine.oeis.a322;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A322836 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where A(n,k) is Chebyshev polynomial of the first kind T_{n}(x), evaluated at x=k.
 * @author Gregory Morse
 */
public class A322836 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A322836() {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        return OrthogonalPolynomialValues.chebyshev(n, k, false);
      }
    });
  }
}
