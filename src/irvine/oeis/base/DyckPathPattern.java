package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.z.Z;

/**
 * Counts overlapping occurrences of a step pattern in Dyck paths.
 * @author Gregory Morse
 */
public final class DyckPathPattern {

  /** The allowed paths and their indexing by length or semilength. */
  public enum Mode {
    /** Complete Dyck paths. */
    DYCK,
    /** Complete Dyck paths with no triple rise or triple fall. */
    SHORT_RUNS,
    /** Nonnegative prefixes of Dyck paths, indexed by length. */
    PREFIX,
    /** Complete Dyck paths with no peak at height one. */
    HILL_FREE,
    /** Paths with horizontal steps allowed at height zero, indexed by length. */
    DISPERSED
  }

  private final Mode mMode;
  private final IntPredicate mStartHeight;
  private final int mDisplacement;
  private final int mLength;
  private final int[][] mTransition;
  private final int[][] mMark;
  private final int mPeriod;
  private final int mLimit;
  private final List<Z[]> mRows = new ArrayList<>();
  private Z[][] mLayer = {{Z.ONE}};
  private int mStep = 0;
  private int mHits = 0;

  /**
   * Construct the counter.
   * @param pattern binary step pattern (1 up, 0 down)
   * @param limit largest number of occurrences to count, or -1 for no limit
   */
  public DyckPathPattern(final String pattern, final int limit) {
    this(pattern, limit, -1, Mode.DYCK);
  }

  DyckPathPattern(final String pattern, final int limit, final int startHeight, final Mode mode) {
    this(pattern, limit, h -> startHeight < 0 || h == startHeight, mode);
  }

  DyckPathPattern(final String pattern, final int limit, final IntPredicate startHeight, final Mode mode) {
    mMode = mode;
    mLength = pattern.length();
    mLimit = limit;
    mStartHeight = startHeight;
    mDisplacement = pattern.chars().map(d -> d == '1' ? 1 : -1).sum();
    final int runs = mode == Mode.SHORT_RUNS ? 5 : (mode == Mode.HILL_FREE ? 2 : 1);
    final int alphabet = mode == Mode.DISPERSED ? 3 : 2;
    mTransition = new int[mLength * runs][alphabet];
    mMark = new int[mLength * runs][alphabet];
    int overlap = 0;
    for (int s = 0; s < mLength; ++s) {
      for (int d = 0; d < 2; ++d) {
        final String word = pattern.substring(0, s) + (char) ('0' + d);
        final boolean hit = word.equals(pattern);
        int k = Math.min(mLength - 1, word.length());
        while (!word.endsWith(pattern.substring(0, k))) {
          --k;
        }
        if (hit) {
          overlap = k;
        }
        for (int run = 0; run < runs; ++run) {
          final int state = s * runs + run;
          final int nextRun = mode == Mode.SHORT_RUNS ? nextRun(run, d) : (mode == Mode.HILL_FREE ? d : 0);
          mTransition[state][d] = nextRun < 0 ? -1 : k * runs + nextRun;
          mMark[state][d] = hit ? 1 : 0;
        }
      }
    }
    // Transition 2 of a dispersed path is a ground step. The default
    // state and mark (both zero) restart the matcher without a hit.
    mPeriod = mLength - overlap;
    mRows.add(new Z[] {Z.ONE});
  }

  // Run 0 is empty; 1,2 count trailing downs and 3,4 trailing ups.
  private static int nextRun(final int run, final int digit) {
    final int first = 2 * digit + 1;
    return run == first + 1 ? -1 : run == first ? first + 1 : first;
  }

  static String binary(final String pattern) {
    return pattern.replace('U', '1').replace('D', '0');
  }

  private void advance(final int n, final boolean prune) {
    final int states = mTransition.length;
    final boolean dispersed = mMode == Mode.DISPERSED;
    final boolean byLength = dispersed || mMode == Mode.PREFIX;
    final int stride = dispersed ? 1 : 2;
    final int target = byLength ? n : 2 * n;
    while (mStep < target) {
      final int parity = mStep & (stride - 1);
      final int bound = prune ? Math.min(mStep + 1, target - mStep - 1) : mStep + 1;
      final int max = mStep + 1 < mLength ? 0 : 1 + (mStep + 1 - mLength) / mPeriod;
      final int nextHits = mLimit < 0 ? max : Math.min(mLimit, max);
      final int width = nextHits + 1;
      final Z[][] next = new Z[bound / stride + 1][states * width];
      // Binary steps fix the height parity; a dispersed path needs every height.
      for (int h = 0; h < mLayer.length; ++h) {
        final int y = stride * h + parity;
        final int alphabet = dispersed && y == 0 ? 3 : 2;
        final Z[] counts = mLayer[h];
        for (int s = 0, i = 0; i < counts.length; ++s) {
          for (int k = 0; k <= mHits; ++k, ++i) {
            final Z z = counts[i];
            if (z != null) {
              for (int d = 0; d < alphabet; ++d) {
                final int height = y + (d == 2 ? 0 : 2 * d - 1);
                final int state = mTransition[s][d];
                if (state >= 0 && height >= 0 && height <= bound
                  && !(mMode == Mode.HILL_FREE && height == 0 && (s & 1) != 0)) {
                  final int hits = k + (mMark[s][d] != 0 && mStartHeight.test(height - mDisplacement) ? 1 : 0);
                  if (hits <= nextHits) {
                    final Z[] row = next[height / stride];
                    final int index = state * width + hits;
                    row[index] = row[index] == null ? z : row[index].add(z);
                  }
                }
              }
            }
          }
        }
      }
      mLayer = next;
      mHits = nextHits;
      ++mStep;
      if (!prune && (byLength || (mStep & 1) == 0)) {
        mRows.add(coefficients());
      }
    }
  }

  private Z[] coefficients() {
    final Z[] row = new Z[mHits + 1];
    Arrays.fill(row, Z.ZERO);
    final int heights = mMode == Mode.PREFIX ? mLayer.length : 1;
    for (int h = 0; h < heights; ++h) {
      for (int i = 0; i < mLayer[h].length; ++i) {
        final Z value = mLayer[h][i];
        if (value != null) {
          final int k = i % (mHits + 1);
          row[k] = row[k].add(value);
        }
      }
    }
    return row;
  }

  Z[] row(final int n) {
    advance(n, false);
    return mRows.get(n);
  }

  Z count(final int n, final int k) {
    final Z[] row = row(n);
    return k < row.length ? row[k] : Z.ZERO;
  }

  static Z[] distribution(final int n, final int pattern) {
    final DyckPathPattern counter = new DyckPathPattern(Integer.toBinaryString(pattern), -1);
    counter.advance(n, true);
    final Z[] row = counter.coefficients();
    int last = row.length - 1;
    while (last > 0 && row[last].isZero()) {
      --last;
    }
    return Arrays.copyOf(row, last + 1);
  }
}
