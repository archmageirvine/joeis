package irvine.oeis.a023;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A023902 Theta series of A_11 lattice.
 * @author Sean A. Irvine
 */
public class A023902 extends Sequence0 {

  private int mN = -2;
  private Z[] mTheta = new Z[0];

  private Z[] theta(final int dim, final int limit) {
    // Count vectors by sum of squares. For d coordinates we need only
    // sums 0..d/2: translate every coordinate by t, then reflect if needed.
    List<Z[]> rows = new ArrayList<>();
    final Z[] unit = new Z[limit + 1];
    Arrays.fill(unit, Z.ZERO);
    unit[0] = Z.ONE;
    rows.add(unit);
    final int max = Functions.SQRT.i(limit);
    for (int d = 1; d < dim; ++d) {
      final List<Z[]> next = new ArrayList<>();
      for (int j = 0; j <= (d + 1) / 2; ++j) {
        final Z[] row = new Z[limit + 1];
        Arrays.fill(row, Z.ZERO);
        for (int k = -max; k <= max; ++k) {
          // The last coordinate is k. Write the other d as v_i + t,
          // where the v_i sum to r and |r| <= d/2.
          final int t = Math.floorDiv(j - k + d / 2, d);
          final int r = j - k - d * t;
          final int shift = k * k + t * (2 * r + d * t);
          final Z[] prev = rows.get(Math.abs(r));
          for (int m = Math.abs(r); m <= limit - shift; m += 2) {
            row[m + shift] = row[m + shift].add(prev[m]);
          }
        }
        next.add(row);
      }
      rows = next;
    }
    return rows.get(0);
  }

  protected int dimension() {
    return 11;
  }

  @Override
  public Z next() {
    mN += 2;
    if (mN >= mTheta.length) {
      mTheta = theta(dimension() + 1, Math.max(16, 2 * mN));
    }
    return mTheta[mN];
  }
}
