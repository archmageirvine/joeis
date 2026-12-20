package irvine.oeis.a072;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A072948 Number of permutations p of {1,2,3,...,2n} such that Sum_{k=1..2n} abs(k-p(k)) = 2n.
 * @author Sean A. Irvine
 */
public class A072948 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // Weighted Dyck paths for the Stieltjes fraction. A down-step from h
    // has weight ceil(h/2) and contributes floor(h/2) to the exponent.
    final int n = ++mN;
    final Z[][] paths = new Z[2 * n + 2][n + 1];
    for (final Z[] row : paths) {
      Arrays.fill(row, Z.ZERO);
    }
    paths[0][0] = Z.ONE;
    for (int step = 1; step <= 4 * n; ++step) {
      for (int h = step & 1; h <= Math.min(step, 4 * n - step); h += 2) {
        final int cost = (h + 1) / 2;
        for (int j = 0; j <= n; ++j) {
          final Z up = h == 0 ? Z.ZERO : paths[h - 1][j];
          paths[h][j] = j < cost ? up : up.add(paths[h + 1][j - cost].multiply(h / 2 + 1));
        }
      }
    }
    return paths[0][n];
  }
}
