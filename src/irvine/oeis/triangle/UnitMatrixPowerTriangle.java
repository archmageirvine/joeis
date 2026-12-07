package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * A fixed integral power of a unit lower triangular matrix.
 * @author Gregory Morse
 */
public class UnitMatrixPowerTriangle extends CompletedTriangleView {

  private final long mPower;

  /**
   * Construct the matrix power.
   * @param triangle base matrix
   * @param power exponent
   */
  public UnitMatrixPowerTriangle(final Triangle triangle, final long power) {
    super(triangle);
    mPower = power;
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.powerRow(mSource::get, n, mPower);
  }
}
