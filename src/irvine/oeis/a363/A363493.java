package irvine.oeis.a363;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A363493 Number T(n,k) of partitions of [n] having exactly k parity changes within their blocks, n&gt;=0, 0&lt;=k&lt;=max(0,n-1), read by rows.
 * @author Gregory Morse
 */
public class A363493 extends Sequence0 {

  private final int mLimit;
  private Z[][][] mCounts = {{{Z.ONE}}};
  private Z[] mRow = {};
  private int mN = -1;
  private int mK;

  protected A363493(final int limit) {
    mLimit = limit;
  }

  /** Construct the sequence. */
  public A363493() {
    this(Integer.MAX_VALUE);
  }

  protected Z[] nextRow() {
    if (++mN == 0) {
      return new Z[] {Z.ONE};
    }
    final int size = Math.min(mN - 1, mLimit) + 1;
    final Z[] row = new Z[size];
    Arrays.fill(row, Z.ZERO);
    // Index blocks by whether their last element has the parity of n or the opposite parity.
    final Z[][][] counts = new Z[(mN + 1) / 2 + 1][mN / 2 + 1][size];
    for (final Z[][] slice : counts) {
      for (final Z[] v : slice) {
        Arrays.fill(v, Z.ZERO);
      }
    }
    for (int i = 1; i < counts.length; ++i) {
      for (int j = 0; j < counts[i].length; ++j) {
        final Z[] start = mCounts[j][i - 1];
        final Z[] same = i < mCounts[j].length ? mCounts[j][i] : null;
        final Z[] change = j + 1 < mCounts.length ? mCounts[j + 1][i - 1] : null;
        for (int k = 0; k < size; ++k) {
          Z t = k < start.length ? start[k] : Z.ZERO;
          if (same != null && k < same.length) {
            t = t.add(same[k].multiply(i));
          }
          if (change != null && k > 0) {
            t = t.add(change[k - 1].multiply(j + 1));
          }
          counts[i][j][k] = t;
          row[k] = row[k].add(t);
        }
      }
    }
    mCounts = counts;
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = nextRow();
      mK = 0;
    }
    return mRow[mK++];
  }
}
