package irvine.oeis.triangle;

import irvine.math.api.Matrix;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Power of a lower triangular matrix whose diagonal need not be unit.
 * @author Gregory Morse
 */
public class LowerMatrixPowerTriangle extends CompletedTriangleView {

  private final long mPower;

  /**
   * Construct the matrix power.
   * @param triangle base matrix
   * @param power exponent
   */
  protected LowerMatrixPowerTriangle(final Triangle triangle, final long power) {
    super(triangle);
    mPower = power;
  }

  static Z[] powerRow(final Triangle triangle, final int n, final long power) {
    final MatrixRing<Z> ring = new MatrixRing<>(n + 1L, Integers.SINGLETON);
    final Matrix<Z> matrix = new DefaultMatrix<>(n + 1L, n + 1L, Z.ZERO);
    for (int i = 0; i <= n; ++i) {
      for (int j = 0; j <= i; ++j) {
        matrix.set(i, j, triangle.get(i, j));
      }
    }
    final Matrix<Z> powered = ring.pow(matrix, power);
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = powered.get(n, k);
    }
    return row;
  }

  @Override
  protected Z[] computeRow(final int n) {
    return powerRow(mSource, n, mPower);
  }
}
