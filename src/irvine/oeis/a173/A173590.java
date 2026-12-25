package irvine.oeis.a173;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A173590 T(n, k) = k^n*U(n, (1/k + k)/2) + (n + 1)^(k - 1)*U(k - 1, (1/(n + 1) + n + 1)/2), where U(n,x) is the n-th Chebyshev polynomial of the second kind, square array read by antidiagonals (n &gt;= 0, k &gt;= 1).
 * @author Gregory Morse
 */
public class A173590 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A173590() {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        return OrthogonalPolynomialValues.scaledSecond(n, k + 1, false).add(OrthogonalPolynomialValues.scaledSecond(k, n + 1, false));
      }
    });
  }
}
