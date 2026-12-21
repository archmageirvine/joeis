package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.a008.A008459;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A101980 Matrix logarithm of A008459 (squared entries of Pascal's triangle), read by rows.
 * @author Gregory Morse
 */
public class A101980 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A101980() {
    super(Triangle.asTriangle(new A008459()));
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
