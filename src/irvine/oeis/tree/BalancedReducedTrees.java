package irvine.oeis.tree;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EulerTransform;

/**
 * Series-reduced rooted trees with all leaves at the same height.
 * @author Gregory Morse
 */
public class BalancedReducedTrees extends Sequence1 {

  private final Sequence mLeaves;
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Sequence> mLevels = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param leaves number of leaf types by positive weight
   */
  public BalancedReducedTrees(final Sequence leaves) {
    mLeaves = leaves;
  }

  private Z get(final long n, final int h) {
    final Z[] row = mRows.get(Math.toIntExact(n - 1));
    return h < row.length ? row[h] : Z.ZERO;
  }

  /** Counts at each possible height for the next weight. */
  protected Z[] nextRow() {
    final int n = mRows.size() + 1;
    // A tree of height h has at least 2^h leaves.
    final Z[] row = new Z[Integer.SIZE - Integer.numberOfLeadingZeros(n)];
    mRows.add(row);
    row[0] = mLeaves.next();
    for (int h = 1; h < row.length; ++h) {
      if (h > mLevels.size()) {
        final int prev = h - 1;
        mLevels.add(new EulerTransform(1, new LambdaSequence(1, k -> get(k, prev))).skip(n - 1));
      }
      // A root has a multiset of children, excluding singletons.
      row[h] = mLevels.get(h - 1).next().subtract(row[h - 1]);
    }
    return row;
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z count : nextRow()) {
      sum = sum.add(count);
    }
    return sum;
  }
}
