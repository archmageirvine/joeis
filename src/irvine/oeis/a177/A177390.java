package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A177390 Triangle T where the g.f. of row n of T^(2n) = (2n^2 + y)^n for n&gt;=0, as read by rows, where T^n denotes the n-th matrix power of T.
 * @author Gregory Morse
 */
public class A177390 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] powered = UnitTriangularMatrix.binomialRow(n, 2L * n * n);
    return UnitTriangularMatrix.solvePowerRow(this::get, powered, 2L * n);
  }
}
