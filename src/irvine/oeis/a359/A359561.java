package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.Sequence0;

/**
 * A359561 a(n) is the determinant of an n X n Hermitian Toeplitz matrix whose first row consists of n, (n-1)*i, (n-2)*i, ..., 3*i, 2*i, i, where i denotes the imaginary unit.
 * @author Gregory Morse
 */
public class A359561 extends Sequence0 {

  private int mN = -1;

  // Fraction-free elimination over the Gaussian integers.
  protected static Z determinant(final int[] row) {
    final int n = row.length;
    final Zi[][] a = new Zi[n][n];
    for (int i = 0; i < n; ++i) {
      a[i][i] = new Zi(row[0]);
      for (int j = i + 1; j < n; ++j) {
        a[i][j] = new Zi(0, row[j - i]);
        a[j][i] = a[i][j].conjugate();
      }
    }
    boolean positive = true;
    Zi prev = Zi.ONE;
    for (int k = 0; k < n; ++k) {
      int r = k;
      while (r < n && Zi.ZERO.equals(a[r][k])) {
        ++r;
      }
      if (r == n) {
        return Z.ZERO;
      }
      if (r != k) {
        final Zi[] tmp = a[k];
        a[k] = a[r];
        a[r] = tmp;
        positive = !positive;
      }
      for (int i = k + 1; i < n; ++i) {
        for (int j = k + 1; j < n; ++j) {
          a[i][j] = a[i][j].multiply(a[k][k]).subtract(a[i][k].multiply(a[k][j])).divide(prev);
        }
      }
      prev = a[k][k];
    }
    return positive ? prev.re() : prev.re().negate();
  }

  @Override
  public Z next() {
    final int[] row = new int[++mN];
    for (int i = 0; i < mN; ++i) {
      row[i] = mN - i;
    }
    return determinant(row);
  }
}
