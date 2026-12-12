package irvine.oeis;

import java.util.function.IntPredicate;

import irvine.math.IntegerUtils;
import irvine.math.z.Z;

/**
 * Counts and total inversion numbers for permutations with prescribed descent sets.
 * @author Gregory Morse
 */
public class DescentSetPermutationSequence extends AbstractSequence {

  /** Order in which to visit subsets of the candidate positions. */
  protected enum Order {
    SIZE_LEX, GRAY
  }

  private static final class RankCounts {
    private Z[] mCount = {Z.ONE};
    private Z[] mInv;

    private RankCounts(final boolean inversions) {
      mInv = inversions ? new Z[] {Z.ZERO} : null;
    }

    private static Z sum(final Z[] row) {
      Z total = Z.ZERO;
      for (final Z x : row) {
        total = total.add(x);
      }
      return total;
    }

    private Z total() {
      return sum(mInv == null ? mCount : mInv);
    }

    private void append(final boolean up, final boolean down) {
      final int n = mCount.length;
      final Z[] next = new Z[n + 1];
      final Z[] nextInv = mInv == null ? null : new Z[n + 1];
      Z count = down ? sum(mCount) : Z.ZERO;
      Z inv = down && mInv != null ? sum(mInv) : Z.ZERO;
      for (int r = 0; r <= n; ++r) {
        // Old last ranks below r give rises; those at or above r give descents.
        // Inserting the final value at rank r adds n-r inversions.
        next[r] = count;
        if (nextInv != null) {
          nextInv[r] = inv.add(count.multiply(n - r));
        }
        if (r < n && up != down) {
          count = up ? count.add(mCount[r]) : count.subtract(mCount[r]);
          if (nextInv != null) {
            inv = up ? inv.add(mInv[r]) : inv.subtract(mInv[r]);
          }
        }
      }
      mCount = next;
      mInv = nextInv;
    }
  }

  private static final class Rows extends Sequence0 {
    private final Order mOrder;
    private final boolean mContained;
    private final boolean mInversions;
    private int[] mSubset = {};
    private Z mIndex = Z.ZERO;
    private int mN = 0;

    private Rows(final Order order, final boolean contained, final boolean inversions) {
      mOrder = order;
      mContained = contained;
      mInversions = inversions;
    }

    private Z count(final IntPredicate descents) {
      final RankCounts counts = new RankCounts(mInversions);
      for (int i = 0; i < mN - 1; ++i) {
        final boolean down = descents.test(i);
        counts.append(!down || mContained, down);
      }
      return counts.total();
    }

    private void advanceSubset() {
      final int positions = Math.max(0, mN - 1);
      for (int i = mSubset.length - 1; i >= 0; --i) {
        if (mSubset[i] < positions - mSubset.length + i) {
          ++mSubset[i];
          for (int j = i + 1; j < mSubset.length; ++j) {
            mSubset[j] = mSubset[j - 1] + 1;
          }
          return;
        }
      }
      if (mSubset.length == positions) {
        ++mN;
        mSubset = new int[0];
      } else {
        mSubset = IntegerUtils.identity(new int[mSubset.length + 1]);
      }
    }

    @Override
    public Z next() {
      if (mOrder == Order.GRAY) {
        final Z mask = mIndex.xor(mIndex.shiftRight(1));
        final Z result = count(mask::testBit);
        mIndex = mIndex.add(1);
        if (mIndex.bitLength() > Math.max(0, mN - 1)) {
          ++mN;
          mIndex = Z.ZERO;
        }
        return result;
      }
      Z mask = Z.ZERO;
      for (final int i : mSubset) {
        mask = mask.setBit(i);
      }
      final Z result = count(mask::testBit);
      advanceSubset();
      return result;
    }
  }

  private final Sequence mSeq;

  /**
   * Vary the permutation size with a fixed rule for descent positions.
   * @param descent true at each required descent position, starting with position 1
   * @param inversions return the total inversion number instead of the count
   */
  protected DescentSetPermutationSequence(final IntPredicate descent, final boolean inversions) {
    super(0);
    final RankCounts counts = new RankCounts(inversions);
    mSeq = new LambdaSequence(0, n -> {
      if (n > 1) {
        final boolean down = descent.test(Math.toIntExact(n - 1));
        counts.append(!down, down);
      }
      return counts.total();
    });
  }

  /**
   * List all descent subsets for each size.
   * @param order order of subsets within a row
   * @param contained require descent-set containment instead of equality
   * @param inversions return total inversions instead of the count
   */
  protected DescentSetPermutationSequence(final Order order, final boolean contained, final boolean inversions) {
    super(0);
    mSeq = new Rows(order, contained, inversions);
  }

  @Override
  public Z next() {
    return mSeq.next();
  }
}
