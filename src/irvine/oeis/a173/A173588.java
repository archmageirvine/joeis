package irvine.oeis.a173;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A173588 T(n,k) = (k^n)*U(n, (1/k + k)/2), where U(n,x) is the n-th Chebyshev polynomial of the second kind, square array read by antidiagonals upward (n &gt;= 0, k &gt;= 1).
 * @author Gregory Morse
 */
public class A173588 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A173588() {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        return OrthogonalPolynomialValues.scaledSecond(k, n + 1, false);
      }
    });
  }
}
