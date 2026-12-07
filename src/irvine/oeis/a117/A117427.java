package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A117427 Triangle T, read by rows, equal to the matrix square of triangle A117418; also equals a column bisection of triangle A117418: column 2k+1 of T^(1/2) equals column k of T.
 * @author Gregory Morse
 */
public class A117427 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A117427() {
    super(new A117418());
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.powerRow(mSource::get, n, 2);
  }
}
