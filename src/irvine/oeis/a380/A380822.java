package irvine.oeis.a380;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380822 Triangle read by rows: T(n,k) is the number of compositions of n with k pairs of equal adjacent parts and all parts in standard order.
 * @author Gregory Morse
 */
public class A380822 extends Sequence1 {

  private final List<Z[][][]> mRows = new ArrayList<>();
  private Z[] mRow = new Z[0];
  private int mK = 0;

  /** Construct the sequence. */
  public A380822() {
    mRows.add(new Z[][][] {{{Z.ONE}}});
  }

  private void step() {
    final int n = mRows.size();
    final int bound = (Functions.SQRT.i(8L * n + 1) - 1) / 2;
    final Z[][][] row = new Z[bound + 1][][];
    mRow = new Z[n];
    Arrays.fill(mRow, Z.ZERO);
    // For each maximum m, column 0 totals all final parts.
    for (int m = 1; m <= bound; ++m) {
      row[m] = new Z[m + 1][n];
      Arrays.fill(row[m][0], Z.ZERO);
      for (int d = 1; d <= m; ++d) {
        final Z[][][] prev = mRows.get(n - d);
        final Z[] end = row[m][d];
        Arrays.fill(end, Z.ZERO);
        if (m < prev.length) {
          for (int k = 0; k < prev[m][0].length; ++k) {
            end[k] = end[k].add(prev[m][0][k]).subtract(prev[m][d][k]);
            end[k + 1] = prev[m][d][k];
          }
        }
        if (d == m && prev[m - 1] != null) {
          final Z[] fresh = prev[m - 1][0];
          for (int k = 0; k < fresh.length; ++k) {
            end[k] = end[k].add(fresh[k]);
          }
        }
        for (int k = 0; k < n; ++k) {
          row[m][0][k] = row[m][0][k].add(end[k]);
        }
      }
      for (int k = 0; k < n; ++k) {
        mRow[k] = mRow[k].add(row[m][0][k]);
      }
    }
    mRows.add(row);
    if (n > bound + 1) {
      mRows.set(n - bound - 1, null);
    }
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      step();
      mK = 0;
    }
    return mRow[mK++];
  }
}
