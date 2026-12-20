package irvine.oeis.a006;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A006958 Number of parallelogram polyominoes with n cells (also called staircase polyominoes, although that term is overused).
 * @author Sean A. Irvine
 */
public class A006958 extends Sequence1 {

  private final List<Z[]> mRows = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mRows.size() + 1;
    final Z[] row = new Z[n];
    row[n - 1] = Z.ONE;
    Z sum = Z.ONE;
    for (int h = 1; h < n; ++h) {
      // A new column of height h overlaps the preceding column of height k
      // in any number of cells from 1 to min(h,k).
      final Z[] prev = mRows.get(n - h - 1);
      Z count = Z.ZERO;
      for (int k = 1; k <= prev.length; ++k) {
        count = count.add(prev[k - 1].multiply(Math.min(h, k)));
      }
      row[h - 1] = count;
      sum = sum.add(count);
    }
    mRows.add(row);
    return sum;
  }
}
