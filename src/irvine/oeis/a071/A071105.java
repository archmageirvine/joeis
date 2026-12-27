package irvine.oeis.a071;

import irvine.math.group.IntegerField;
import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A071105 Number of perfect matchings in variant of right triangle graph with n edges.
 * @author Gregory Morse
 */
public class A071105 extends Sequence0 {

  private int mN = -1;

  private void edge(final DefaultMatrix<Z> matrix, final int i, final int j, final Z sign) {
    matrix.set(i, j, sign);
    matrix.set(j, i, sign.negate());
  }

  @Override
  public Z next() {
    final int n = ++mN * (mN + 1) / 2;
    if (n == 0) {
      return Z.ONE;
    }
    if ((n & 1) != 0) {
      return Z.ZERO;
    }
    // Kasteleyn orientation: every bounded triangular face is clockwise odd.
    final DefaultMatrix<Z> matrix = new DefaultMatrix<>(n, n, Z.ZERO);
    int i = 0;
    for (int x = 0; x < mN; ++x) {
      final Z sign = (x & 1) == 0 ? Z.ONE : Z.NEG_ONE;
      for (int y = 0; y <= x; ++y, ++i) {
        if (y > 0) {
          edge(matrix, i - 1, i, sign);
        }
        if (y < x) {
          edge(matrix, i - x, i, Z.ONE);
        }
        if (((x + y) & 1) == 0) {
          if (y > 0) {
            edge(matrix, i - x - 1, i, sign);
          }
          if (y + 1 < x) {
            edge(matrix, i - x + 1, i, sign);
          }
        }
      }
    }
    return new MatrixField<>(n, IntegerField.SINGLETON).det(matrix).sqrt();
  }
}
