package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A104986 Matrix logarithm of triangle A104980.
 * @author Gregory Morse
 */
public class A104986 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A104986() {
    super(new A104980());
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
