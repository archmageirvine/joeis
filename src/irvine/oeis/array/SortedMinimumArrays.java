package irvine.oeis.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Distinct neighborhood minima of arrays with lexicographically sorted rows and columns.
 * Read one input row ahead to finish an output row. Determinize the possible input
 * histories for each output prefix so multiple preimages contribute only once.
 * @author Gregory Morse
 */
public class SortedMinimumArrays extends Sequence1 {

  private final int mWidth;
  private final int mBase;
  private final int mRows;
  private final int[] mPlace;
  private final boolean mReverseRows;
  private final int[] mAcross;
  private final int[] mAbove;
  private final int[] mBelow;
  private final int[] mTies;
  private final int[] mWrong;
  private final int[][] mMin;
  private final Map<Set<Integer>, Integer> mIndex = new HashMap<>();
  private final List<Set<Integer>> mStates = new ArrayList<>();
  private final List<int[]> mTransitions = new ArrayList<>();
  private final List<Integer> mEnds = new ArrayList<>();
  private Z[] mCounts = null;

  private int digit(final int row, final int column) {
    return column < 0 || column >= mWidth ? mBase - 1 : row / mPlace[column] % mBase;
  }

  /**
   * Construct the transfer.
   * @param width number of columns
   * @param base alphabet size
   * @param horizontal include horizontal neighbors
   * @param vertical include vertical neighbors
   * @param diagonal include main diagonal neighbors
   * @param antidiagonal include opposite diagonal neighbors
   * @param reverseRows sort rows in decreasing order
   * @param reverseColumns sort columns in decreasing order
   */
  protected SortedMinimumArrays(final int width, final int base, final boolean horizontal, final boolean vertical, final boolean diagonal, final boolean antidiagonal, final boolean reverseRows, final boolean reverseColumns) {
    mWidth = width;
    mBase = base;
    mReverseRows = reverseRows;
    mPlace = new int[width];
    int scale = 1;
    for (int k = width - 1; k >= 0; --k) {
      mPlace[k] = scale;
      scale = Math.multiplyExact(scale, base);
    }
    mRows = scale;
    mAcross = new int[mRows];
    mAbove = new int[mRows];
    mBelow = new int[mRows];
    mTies = new int[mRows];
    mWrong = new int[mRows];
    mMin = new int[mRows][mRows];
    for (int r = 0; r < mRows; ++r) {
      mAcross[r] = project(r, horizontal, true, horizontal);
      mAbove[r] = project(r, diagonal, vertical, antidiagonal);
      mBelow[r] = project(r, antidiagonal, vertical, diagonal);
      for (int k = 1; k < width; ++k) {
        final int cmp = digit(r, k - 1) - digit(r, k);
        if (cmp == 0) {
          mTies[r] |= 1 << k;
        } else if (reverseColumns ? cmp < 0 : cmp > 0) {
          mWrong[r] |= 1 << k;
        }
      }
      for (int s = 0; s < mRows; ++s) {
        for (int k = 0; k < width; ++k) {
          mMin[r][s] += Math.min(digit(r, k), digit(s, k)) * mPlace[k];
        }
      }
    }
  }

  private int project(final int row, final boolean left, final boolean center, final boolean right) {
    int result = 0;
    for (int k = 0; k < mWidth; ++k) {
      int v = center ? digit(row, k) : mBase - 1;
      if (left) {
        v = Math.min(v, digit(row, k - 1));
      }
      if (right) {
        v = Math.min(v, digit(row, k + 1));
      }
      result += v * mPlace[k];
    }
    return result;
  }

  // A state stores the last input row, its unfinished minimum and the
  // adjacent columns whose prefixes are still equal.
  private int state(final int row, final int pending, final int ties) {
    return (ties * mRows + row) * mRows + pending;
  }

  private int index(final Set<Integer> states) {
    return mIndex.computeIfAbsent(states, s -> {
      final Set<Integer> last = new HashSet<>();
      for (final int code : s) {
        last.add(code % mRows);
      }
      mEnds.add(last.size());
      mStates.add(s);
      return mStates.size() - 1;
    });
  }

  private int[] transitions(final Set<Integer> states) {
    final Map<Integer, Set<Integer>> byOutput = new HashMap<>();
    for (final int code : states) {
      final int row = code / mRows % mRows;
      final int ties = code / mRows / mRows;
      for (int r = mReverseRows ? 0 : row; r <= (mReverseRows ? row : mRows - 1); ++r) {
        if ((ties & mWrong[r]) == 0) {
          final int output = mMin[code % mRows][mBelow[r]];
          final int next = state(r, mMin[mAcross[r]][mAbove[row]], ties & mTies[r]);
          byOutput.computeIfAbsent(output, k -> new HashSet<>()).add(next);
        }
      }
    }
    return byOutput.values().stream().mapToInt(this::index).toArray();
  }

  @Override
  public Z next() {
    if (mCounts == null) {
      final Set<Integer> start = new HashSet<>();
      for (int r = 0; r < mRows; ++r) {
        if (mWrong[r] == 0) {
          start.add(state(r, mAcross[r], mTies[r]));
        }
      }
      index(start);
      mCounts = new Z[] {Z.ONE};
    } else {
      while (mTransitions.size() < mCounts.length) {
        mTransitions.add(transitions(mStates.get(mTransitions.size())));
      }
      final Z[] counts = new Z[mStates.size()];
      java.util.Arrays.fill(counts, Z.ZERO);
      for (int i = 0; i < mCounts.length; ++i) {
        if (!mCounts[i].isZero()) {
          for (final int target : mTransitions.get(i)) {
            counts[target] = counts[target].add(mCounts[i]);
          }
        }
      }
      mCounts = counts;
    }
    Z total = Z.ZERO;
    for (int i = 0; i < mCounts.length; ++i) {
      total = total.add(mCounts[i].multiply(mEnds.get(i)));
    }
    return total;
  }
}
