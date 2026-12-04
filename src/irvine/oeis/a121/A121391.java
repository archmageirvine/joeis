package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A121391 Triangle T, read by rows, where column k equals column k of T^(k+1) shift down 1 row, with T(n,n)=T(n+1,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A121391 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      row[k] = UnitTriangularMatrix.powerRow(this::get, n - 1, k + 1L)[k];
    }
    return row;
  }
}
