package irvine.oeis.a402;

import irvine.math.api.Matrix;
import irvine.math.group.IntegerField;
import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402693 Number of perfect matchings in the 2n X 2n cylindrical grid graph P_2n X C_2n with the diagonal edges from (i,j) to (i+1,j+1 mod 2n) added, i.e., on a 2n X 2n cylinder of the triangular lattice.
 * @author Sean A. Irvine
 */
public class A402693 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }

    final int l = 2 * mN;
    final int size = l * l;
    final MatrixField<Z> mf = new MatrixField<>(size, IntegerField.SINGLETON);
    Z max = Z.ZERO;

    // Directions: (1,0), (0,1), (1,1).
    final int[] dx = {1, 0, 1};
    final int[] dy = {0, 1, 1};
    for (int f = 0; f <= 1; ++f) {
      final Matrix<Z> k = new DefaultMatrix<>(size, size, Z.ZERO);
      for (int x = 0; x < l; ++x) {
        for (int y = 0; y < l; ++y) {
          final int i = x * l + y;
          for (int d = 0; d < 3; ++d) {
            final int x2 = x + dx[d];
            if (x2 >= l) {
              continue;
            }
            final int y2 = (y + dy[d]) % l;
            final int j = x2 * l + y2;
            int s = 1;
            if (d < 2 && (x & 1) == 0) {
              s = -s;
            }
            if (f == 1 && y + dy[d] == l) {
              s = -s;
            }
            k.set(i, j, k.get(i, j).add(Z.valueOf(s)));
            k.set(j, i, k.get(j, i).subtract(Z.valueOf(s)));
          }
        }
      }
      final Z det = mf.det(k).abs();
      if (det.compareTo(max) > 0) {
        max = det;
      }
    }
    return max.sqrt();
  }
}
