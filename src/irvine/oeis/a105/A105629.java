package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A105629 Triangular matrix, read by rows, equal to the matrix logarithm of triangle A105623.
 * @author Gregory Morse
 */
public class A105629 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A105629() {
    super(new A105623());
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
