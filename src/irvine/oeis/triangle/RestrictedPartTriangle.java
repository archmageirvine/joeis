package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Partitions by number of parts, with restricted part sizes.
 * @author Gregory Morse
 */
public class RestrictedPartTriangle extends Sequence0 {

  private final IntPredicate mAllowed;
  private final boolean mDistinct;
  private final boolean mPad;
  private Z[][] mRows = {{Z.ONE}};
  private int mN = 0;
  private int mK = -1;

  /**
   * Construct the triangle.
   * @param allowed allowed positive part sizes
   * @param distinct whether a size may occur at most once
   * @param pad extend row n through column n instead of dropping trailing zeros
   */
  protected RestrictedPartTriangle(final IntPredicate allowed, final boolean distinct, final boolean pad) {
    mAllowed = allowed;
    mDistinct = distinct;
    mPad = pad;
  }

  private void extend(final int limit) {
    mRows = new Z[limit + 1][0];
    mRows[0] = new Z[] {Z.ONE};
    for (int p = 1; p <= limit; ++p) {
      if (mAllowed.test(p)) {
        // Descending totals prevent reuse of the current part.
        for (int i = p; i <= limit; ++i) {
          final int n = mDistinct ? limit - i + p : i;
          final Z[] prev = mRows[n - p];
          if (prev.length > 0 && mRows[n].length <= prev.length) {
            mRows[n] = Arrays.copyOf(mRows[n], prev.length + 1);
          }
          final Z[] row = mRows[n];
          for (int k = 0; k < prev.length; ++k) {
            if (prev[k] != null) {
              row[k + 1] = row[k + 1] == null ? prev[k] : row[k + 1].add(prev[k]);
            }
          }
        }
      }
    }
  }

  /**
   * Largest number of parts in a partition of n, or zero if none exists.
   * @param n nonnegative integer
   * @return largest number of parts
   */
  public int maxParts(final int n) {
    if (n >= mRows.length) {
      extend(Math.max(n, 2 * mRows.length - 1));
    }
    return Math.max(0, mRows[n].length - 1);
  }

  @Override
  public Z next() {
    if (++mK > (mPad ? mN : maxParts(mN))) {
      mK = 0;
      if (++mN == mRows.length) {
        extend(2 * mN - 1);
      }
    }
    final Z[] row = mRows[mN];
    return mK < row.length && row[mK] != null ? row[mK] : Z.ZERO;
  }
}
