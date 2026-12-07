package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A132870 Triangle T, read by rows, where the g.f. of row n of T^n = (n^2 + y)^n for 0 &lt;= n &lt;= 29, where T^n denotes the n-th power of T considered as (lower-left) matrix.
 * @author Gregory Morse
 */
public class A132870 extends CompletedRowTriangle {

  @Override
  public Z next() {
    // The OEIS definition is finite: the next row contains a noninteger entry.
    return mRow == 29 && mCol == 29 ? null : super.next();
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.solvePowerRow(this::get, UnitTriangularMatrix.binomialRow(n, (long) n * n), n);
  }
}
