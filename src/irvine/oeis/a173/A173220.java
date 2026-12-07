package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A173220 Triangle L, read by rows, equal to the matrix log of triangle A173210.
 * @author Gregory Morse
 */
public class A173220 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A173220() {
    super(new A173210());
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
