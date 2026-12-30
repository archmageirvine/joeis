package irvine.oeis.a071;

import irvine.math.group.IntegerField;
import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A071097 Number of ways to tile Aztec diamond of order n with 2 squares removed with dominoes.
 * @author Gregory Morse
 */
public class A071097 extends Sequence2 {

  private int mN = 1;

  @Override
  public Z next() {
    final int n = ++mN;
    final int[][] index = new int[2 * n + 2][2 * n + 2];
    final int[] count = new int[2];
    for (int x = 1; x <= 2 * n; ++x) {
      for (int y = 1; y <= 2 * n; ++y) {
        if (Math.abs(2 * x - 1 - 2 * n) + Math.abs(2 * y - 1 - 2 * n) <= 2 * n
          && !(x == n + 2 && y == n) && !(x == n && y == n + 1)) {
          index[x][y] = ++count[(x + y) & 1];
        }
      }
    }
    // Kasteleyn signs alternate by column. Reverse the edge crossing the cut joining the two holes.
    final DefaultMatrix<Z> m = new DefaultMatrix<>(count[0], count[1], Z.ZERO);
    for (int x = 1; x <= 2 * n; ++x) {
      for (int y = 1 + ((x + 1) & 1); y <= 2 * n; y += 2) {
        final int row = index[x][y] - 1;
        if (row >= 0) {
          for (int d = -1; d <= 1; d += 2) {
            if (index[x + d][y] != 0) {
              m.set(row, index[x + d][y] - 1, Z.ONE);
            }
            if (index[x][y + d] != 0) {
              final boolean cut = x == n + 1 && Math.min(y, y + d) == n;
              m.set(row, index[x][y + d] - 1, ((x & 1) == 0) == cut ? Z.ONE : Z.NEG_ONE);
            }
          }
        }
      }
    }
    return new MatrixField<>(count[0], IntegerField.SINGLETON).det(m).abs();
  }
}
