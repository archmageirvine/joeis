package irvine.oeis.a134;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A134090 Triangle, read by rows, where T(n,k) = [(I + D*C)^n](n,k); that is, row n of T = row n of (I + D*C)^n for n&gt;=0 where C denotes Pascal's triangle, I the identity matrix and D a matrix where D(n+1,n)=1 and zeros elsewhere.
 * @author Gregory Morse
 */
public class A134090 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    // Strict lower part of I + D*C, where D is the down-shift.
    return UnitTriangularMatrix.powerRow((i, j) -> Binomial.binomial(i - 1, j), n, n);
  }
}
