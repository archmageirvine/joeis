package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A113290 Matrix logarithm of triangle A113287.
 * @author Gregory Morse
 */
public class A113290 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A113290() {
    super(Triangle.asTriangle(new A113287()));
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
