package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A132870 Integer rows 0 through 29 of the triangle whose nth power has row polynomial (n^2 + y)^n in row n.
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
