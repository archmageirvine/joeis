package irvine.oeis.a238;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A238859 Compositions with subdiagonal growth: number of compositions (p0, p1, p2, ...) of n with pi - p0 &lt;= i.
 * @author Gregory Morse
 */
public class A238859 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[]> mAbove = new ArrayList<>();
  private final boolean mOneAbove;

  protected A238859(final boolean oneAbove) {
    mOneAbove = oneAbove;
  }

  /** Construct the sequence. */
  public A238859() {
    this(false);
  }

  // Count suffixes summing to n with successive bounds j, j+1, ...
  // Rows become constant at j >= n.
  private Z get(final List<Z[]> rows, final int n, final int j) {
    return n < 0 ? Z.ZERO : rows.get(n)[Math.min(j, n)];
  }

  private Z[] row(final List<Z[]> rows, final int n, final boolean above) {
    final Z[] r = new Z[n + 1];
    r[n] = above ? Z.ZERO : Z.ONE.shiftLeft(Math.max(0, n - 1));
    for (int j = 1; j < n; ++j) {
      // Slide the window for first parts 1..j. If j+1 is used
      // as the exceptional part, its suffix must obey every bound.
      r[j] = get(rows, n - 1, j).add(get(rows, n - 1, j + 1)).subtract(get(rows, n - j - 1, j + 1));
      if (above) {
        r[j] = r[j].add(get(mRows, n - j - 1, j + 1));
      }
    }
    return r;
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    mRows.add(row(mRows, n, false));
    if (mOneAbove) {
      mAbove.add(row(mAbove, n, true));
      return get(mAbove, n, 1);
    }
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      sum = sum.add(get(mRows, n - j, j + 1));
    }
    return sum;
  }
}
