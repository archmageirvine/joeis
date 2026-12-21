package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A111541 Matrix logarithm of triangle A111536.
 * @author Gregory Morse
 */
public class A111541 extends CompletedTriangleView {

  /**
   * Construct the matrix logarithm.
   * @param triangle unit lower triangular matrix
   */
  protected A111541(final Triangle triangle) {
    super(triangle);
  }

  /** Construct the sequence. */
  public A111541() {
    this(new A111536());
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
