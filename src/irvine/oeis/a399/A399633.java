package irvine.oeis.a399;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A399633 Number of perfect matchings in the 2n X 2n toroidal grid graph C_2n X C_2n with the diagonal edges from (i,j) to (i+1 mod 2n, j+1 mod 2n) added, i.e., on a 2n X 2n torus of the triangular lattice.
 * @author Sean A. Irvine
 */
public class A399633 extends Sequence0 {

  // After Dawid Ry&#x142;ko

  private int mN = -1;

  /**
   * Compute the Pfaffian of a skew-symmetric matrix.
   * The matrix is modified during the computation.
   * @param a matrix
   * @return Pfaffian
   */
  private Z pfaffian(final Z[][] a) {
    final int n = a.length;
    Z prev = Z.ONE;
    int sign = 1;

    for (int i = 0; i < n; i += 2) {
      // Find a nonzero pivot in row i.
      int j = i + 1;
      while (j < n && a[i][j].isZero()) {
        ++j;
      }
      if (j == n) {
        return Z.ZERO;
      }

      // Move the pivot into position i+1.
      if (j > i + 1) {
        for (int k = 0; k < n; ++k) {
          final Z t = a[i + 1][k];
          a[i + 1][k] = a[j][k];
          a[j][k] = t;
        }
        for (int k = 0; k < n; ++k) {
          final Z t = a[k][i + 1];
          a[k][i + 1] = a[k][j];
          a[k][j] = t;
        }
        sign = -sign;
      }

      final Z pivot = a[i][i + 1];

      // Fraction-free Pfaffian elimination.
      for (int k = i + 2; k < n; ++k) {
        for (int l = k + 1; l < n; ++l) {
          final Z t = pivot.multiply(a[k][l]).subtract(a[i][k].multiply(a[i + 1][l])).add(a[i][l].multiply(a[i + 1][k]));
          final Z v = t.divide(prev);
          a[k][l] = v;
          a[l][k] = v.negate();
        }
      }
      prev = pivot;
    }

    return sign == 1 ? prev : prev.negate();
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }

    final int l = 2 * mN;
    final int size = l * l;
    // Directions: (1,0), (0,1), (1,1).
    final int[] dx = {1, 0, 1};
    final int[] dy = {0, 1, 1};
    final Z[] p = new Z[4];
    for (int f = 0; f < 4; ++f) {
      final Z[][] k = new Z[size][size];
      for (final Z[] row : k) {
        Arrays.fill(row, Z.ZERO);
      }
      for (int x = 0; x < l; ++x) {
        for (int y = 0; y < l; ++y) {
          final int i = x * l + y;
          for (int d = 0; d < 3; ++d) {
            final int x2 = x + dx[d];
            final int y2 = y + dy[d];
            int s = d < 2 && (x & 1) == 0 ? -1 : 1;
            if ((f & 1) != 0 && x2 == l) {
              s = -s;
            }
            if (f >= 2 && y2 == l) {
              s = -s;
            }
            final int j = (x2 % l) * l + (y2 % l);
            final Z v = Z.valueOf(s);
            k[i][j] = k[i][j].add(v);
            k[j][i] = k[j][i].subtract(v);
          }
        }
      }
      p[f] = pfaffian(k);
    }

    // Compute the four half-sums.
    Z sum = Z.ZERO;
    for (final Z v : p) {
      sum = sum.add(v);
    }
    Z max = Z.ZERO;
    for (final Z v : p) {
      final Z t = sum.subtract(v.multiply(Z.TWO)).abs();
      if (t.compareTo(max) > 0) {
        max = t;
      }
    }
    return max.divide(Z.TWO);
  }
}
