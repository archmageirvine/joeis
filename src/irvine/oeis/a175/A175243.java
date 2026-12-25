package irvine.oeis.a175;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A175243 Array read by antidiagonals: total number of spanning trees R_n(m) of the complete prism K_m X C_n.
 * @author Gregory Morse
 */
public class A175243 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A175243() {
    super(1, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        final int x = n + 2;
        final Z value = OrthogonalPolynomialValues.dilatedSecond(k, x)
          .subtract(k < 2 ? Z.ZERO : OrthogonalPolynomialValues.dilatedSecond(k - 2, x)).subtract(2);
        return value.pow(n - 1).multiply(k).divide(n);
      }
    });
  }
}
