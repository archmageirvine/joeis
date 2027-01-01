package irvine.oeis.a065;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A065188 "Greedy Queens" permutation of the positive integers.
 * @author Sean A. Irvine
 */
public class A065188 extends Sequence1 {

  // After M. F. Hasler

  private final BitSet mRows = new BitSet();
  private final BitSet mSums = new BitSet();
  private final BitSet mDifferences = new BitSet();
  protected int mN = 0;

  // Interleave nonnegative and negative diagonal indices.
  private int diagonal(final int row) {
    final int d = mN - row;
    return d >= 0 ? 2 * d : -2 * d - 1;
  }

  @Override
  public Z next() {
    ++mN;
    int row = mRows.nextClearBit(1);
    while (mSums.get(mN + row) || mDifferences.get(diagonal(row))) {
      row = mRows.nextClearBit(row + 1);
    }
    mRows.set(row);
    mSums.set(mN + row);
    mDifferences.set(diagonal(row));
    return Z.valueOf(row);
  }
}
