package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Partitions using each of the first k indexed denominations at least once, for some k.
 * @author Gregory Morse
 */
public class InitialSupportPartitions extends Sequence1 {

  private static final class Row {
    private final int mPart;
    private final int mMinimum;
    private final List<Z> mCounts = new ArrayList<>();

    private Row(final int part, final int minimum) {
      mPart = part;
      mMinimum = minimum;
    }
  }

  private final Sequence mParts;
  private final List<Row> mRows = new ArrayList<>();
  private int mN = 0;
  private int mMinimum = 0;
  private int mPending;

  /**
   * Construct the sequence.
   * @param parts positive denominations in the order required for the initial support
   */
  protected InitialSupportPartitions(final Sequence parts) {
    mParts = parts;
    mPending = mParts.next().intValueExact();
  }

  @Override
  public Z next() {
    ++mN;
    while (mPending <= mN - mMinimum) {
      mMinimum += mPending;
      mRows.add(new Row(mPending, mMinimum));
      mPending = mParts.next().intValueExact();
    }
    Z total = Z.ZERO;
    for (int j = 0; j < mRows.size(); ++j) {
      final Row row = mRows.get(j);
      final int k = mN - row.mMinimum;
      // Remove one mandatory copy of each part. The remaining copies obey
      // the usual unrestricted coin recurrence, preserving indexed types.
      final Z other = j == 0 ? (k == 0 ? Z.ONE : Z.ZERO) : mRows.get(j - 1).mCounts.get(k);
      final Z value = k < row.mPart ? other : other.add(row.mCounts.get(k - row.mPart));
      row.mCounts.add(value);
      total = total.add(value);
    }
    return total;
  }
}
