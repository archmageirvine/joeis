package irvine.oeis.triangle;

import irvine.math.api.Matrix;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficients of det(A - xI) in ascending order for a family of square matrices.
 * @author Gregory Morse
 */
public abstract class CharacteristicPolynomialTriangle extends CompletedRowTriangle {

  private final Z mInitial;

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param initial entry of row zero
   */
  protected CharacteristicPolynomialTriangle(final int offset, final long initial) {
    setOffset(offset);
    mInitial = Z.valueOf(initial);
  }

  /**
   * Entry of the matrix of order n.
   * @param n order
   * @param i row (one-based)
   * @param j column (one-based)
   * @return matrix entry
   */
  protected abstract Z entry(final int n, final int i, final int j);

  @Override
  protected Z[] computeRow(final int n) {
    if (n == 0) {
      return new Z[] {mInitial};
    }
    final Matrix<Z> a = new DefaultMatrix<>(n, n, Z.ZERO);
    for (int i = 1; i <= n; ++i) {
      for (int j = 1; j <= n; ++j) {
        a.set(i - 1, j - 1, entry(n, i, j));
      }
    }
    // Faddeev-LeVerrier recurrence, starting with the leading coefficient of det(A - xI).
    final MatrixRing<Z> ring = new MatrixRing<>(n, Integers.SINGLETON);
    final Z[] row = new Z[n + 1];
    row[n] = (n & 1) == 0 ? Z.ONE : Z.NEG_ONE;
    Matrix<Z> b = ring.multiply(ring.one(), row[n]);
    for (int k = 1; k <= n; ++k) {
      b = ring.multiply(a, b);
      row[n - k] = ring.trace(b).negate().divide(k);
      if (k < n) {
        b = ring.add(b, ring.multiply(ring.one(), row[n - k]));
      }
    }
    return row;
  }
}
