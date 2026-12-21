package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A107719 Matrix cube-root of triangle A107717.
 * @author Gregory Morse
 */
public class A107719 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A107719() {
    super(new A107717());
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = mSource.get(n, k);
    }
    return UnitTriangularMatrix.solvePowerRow(this::get, row, 3);
  }
}
