package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts words in which each window includes every letter, up to relabeling.
 * @author Gregory Morse
 */
public class WindowCoveringWordSequence extends Sequence1 {

  private static final class Counter {
    private final int mWidth;
    private final Z mMask;
    private final List<Z> mTotals = new ArrayList<>();
    private Map<Z, Z> mStates = new HashMap<>();

    private Counter(final int alphabet, final int slack) {
      mWidth = alphabet + slack;
      mMask = Z.ONE.shiftLeft(mWidth).subtract(1);
      initial(1, slack, 0, Z.ZERO, Z.ONE);
      mTotals.add(sum(mStates));
    }

    private void initial(final int first, final int left, final int used, final Z holes, final Z ways) {
      if (left == 0) {
        mStates.put(holes, ways);
      } else {
        for (int age = first; age <= mWidth - left; ++age) {
          // A position that is not a last occurrence can use any letter
          // whose last occurrence is younger. The last occurrences label
          // the letters uniquely up to permutation.
          initial(age + 1, left - 1, used + 1, holes.setBit(age), ways.multiply(age - used));
        }
      }
    }

    private static Z sum(final Map<Z, Z> states) {
      Z total = Z.ZERO;
      for (final Z value : states.values()) {
        total = total.add(value);
      }
      return total;
    }

    private Z count(final int n) {
      while (mTotals.size() < n) {
        final Map<Z, Z> next = new HashMap<>();
        for (final Map.Entry<Z, Z> entry : mStates.entrySet()) {
          final Z holes = entry.getKey();
          final Z shifted = holes.shiftLeft(1).and(mMask);
          if (!holes.testBit(mWidth - 1)) {
            // The oldest position is the only remaining copy of its letter.
            next.merge(shifted, entry.getValue(), Z::add);
          } else {
            for (int age = 0; age < mWidth - 1; ++age) {
              if (!holes.testBit(age)) {
                next.merge(shifted.setBit(age + 1), entry.getValue(), Z::add);
              }
            }
          }
        }
        mTotals.add(sum(next));
        mStates = next;
      }
      return mTotals.get(n - 1);
    }
  }

  private final int mSlack;
  private final int mColumn;
  private final Map<Integer, Counter> mCounters = new HashMap<>();
  private int mN = 0;
  private int mK = 1;

  /**
   * Construct the sequence.
   * @param slack window length minus alphabet size
   * @param column fixed positive column, or zero to read by antidiagonals
   */
  public WindowCoveringWordSequence(final int slack, final int column) {
    mSlack = slack;
    mColumn = column;
  }

  @Override
  public Z next() {
    if (mColumn > 0) {
      mK = mColumn;
      ++mN;
    } else if (mK == 1) {
      mK = mN + 1;
      mN = 1;
    } else {
      --mK;
      ++mN;
    }
    return mCounters.computeIfAbsent(mK, k -> new Counter(k + 1, mSlack)).count(mN);
  }
}
