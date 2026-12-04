package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A167015 Triangle T, read by rows, where T(n,k) = [T^n](n-k-1,0); i.e., where row n of T equals the initial n terms of column 0 in matrix power T^n, reversed and with an appended '1', for n&gt;0, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A167015 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      row[k] = UnitTriangularMatrix.powerRow(this::get, n - k - 1, n)[0];
    }
    return row;
  }
}
