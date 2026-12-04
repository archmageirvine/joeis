package irvine.oeis.a173;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A173210 Triangle T such that row n of T^n = row n of (I+D)^(n^2) where D is the lower diagonal matrix: D(n+1,n)=n+1, and I is the identity matrix.
 * @author Gregory Morse
 */
public class A173210 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] powered = new Z[n + 1];
    powered[n] = Z.ONE;
    Z falling = Z.ONE;
    for (int k = n - 1; k >= 0; --k) {
      falling = falling.multiply(k + 1L);
      powered[k] = falling.multiply(Binomial.binomial((long) n * n, n - k));
    }
    return UnitTriangularMatrix.solvePowerRow(this::get, powered, n);
  }
}
