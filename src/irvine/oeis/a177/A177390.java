package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A177390 Triangle T whose row n in T^(2*n) has generating function (2*n^2 + y)^n.
 * @author Gregory Morse
 */
public class A177390 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] powered = UnitTriangularMatrix.binomialRow(n, 2L * n * n);
    return UnitTriangularMatrix.solvePowerRow(this::get, powered, 2L * n);
  }
}
