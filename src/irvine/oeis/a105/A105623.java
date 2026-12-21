package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A105623 Matrix square-root of triangle A105615.
 * @author Gregory Morse
 */
public class A105623 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A105623() {
    super(new A105615());
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = mSource.get(n, k);
    }
    return UnitTriangularMatrix.solvePowerRow(this::get, row, 2);
  }
}
