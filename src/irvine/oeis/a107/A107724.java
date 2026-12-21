package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A107724 Matrix logarithm of triangle A107719, read by rows.
 * @author Gregory Morse
 */
public class A107724 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A107724() {
    super(new A107719());
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
