package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import irvine.math.z.Z;

/**
 * Count grids whose crowded windows must still receive up to three zeros.
 * @author Gregory Morse
 */
final class SubtriangleDeficitCounter {

  private static final int START_ONE = 0;
  private static final int START_TWO = 1;
  private static final int START_THREE = 2;
  private static final int TOUCH = 3;
  private static final int AT_ONE = 4;
  private static final int AT_TWO = 5;
  private static final int FINISH = 6;
  private static final int ONE_LEFT = 7;
  private static final int TWO_LEFT = 8;

  private final long[][] mSteps;
  private final int mCacheMask;
  private final int[] mDepth;
  private final long[] mOne;
  private final long[] mTwo;
  private final long[] mThree;
  private final Z[] mCount;

  private SubtriangleDeficitCounter(final long[][] steps) {
    mSteps = steps;
    final int capacity = 1 << Math.min(18, Math.max(5, steps.length / 2));
    mCacheMask = capacity - 1;
    mDepth = new int[capacity];
    mOne = new long[capacity];
    mTwo = new long[capacity];
    mThree = new long[capacity];
    mCount = new Z[capacity];
  }

  private static boolean possible(final long[] step, final long one, final long two, final long three) {
    return (((one | two | three) & step[FINISH]) | ((two | three) & step[ONE_LEFT]) | (three & step[TWO_LEFT])) == 0;
  }

  private Z count(final int depth, final long one, final long two, final long three) {
    if (depth == mSteps.length) {
      return Z.ONE;
    }
    final long hash = (one + Long.rotateLeft(two, 19) + Long.rotateLeft(three, 43)) * 0x9E3779B97F4A7C15L + depth;
    final int key = (int) (hash ^ (hash >>> 32)) & mCacheMask;
    if (mCount[key] != null && mDepth[key] == depth && mOne[key] == one && mTwo[key] == two && mThree[key] == three) {
      return mCount[key];
    }
    final long[] step = mSteps[depth];
    // Selecting a vertex leaves the number of zeros still needed unchanged.
    final long a = one | step[START_ONE];
    final long b = two | step[START_TWO];
    final long c = three | step[START_THREE];
    // An orbit contributes as many zeros as it has vertices inside the window.
    final long zerosOne = (a & ~step[TOUCH]) | (b & step[AT_ONE]) | (c & step[AT_TWO]);
    final long zerosTwo = (b & ~step[TOUCH]) | (c & step[AT_ONE]);
    final long zerosThree = c & ~step[TOUCH];
    final boolean take = possible(step, a, b, c);
    final Z total;
    if (a == zerosOne && b == zerosTwo && c == zerosThree) {
      total = take ? count(depth + 1, a, b, c).shiftLeft(1) : Z.ZERO;
    } else {
      final Z skip = possible(step, zerosOne, zerosTwo, zerosThree)
        ? count(depth + 1, zerosOne, zerosTwo, zerosThree) : Z.ZERO;
      total = take ? skip.add(count(depth + 1, a, b, c)) : skip;
    }
    mDepth[key] = depth;
    mOne[key] = one;
    mTwo[key] = two;
    mThree[key] = three;
    mCount[key] = total;
    return total;
  }

  // Color window intervals so a bit can be reused once its window is finished.
  static Z count(final int size, final List<int[]> windows, final int[] order, final int limit) {
    final List<int[]> ordered = new ArrayList<>();
    for (final int[] window : windows) {
      final int[] cells = Arrays.stream(window).map(v -> order[v]).sorted().toArray();
      ordered.add(cells);
    }
    ordered.sort(Comparator.comparingInt(a -> a[0]));
    final long[][] steps = new long[size][9];
    final int[] right = new int[Long.SIZE];
    Arrays.fill(right, -1);
    for (final int[] cells : ordered) {
      final int first = cells[0];
      int slot = 0;
      while (slot < right.length && right[slot] >= first) {
        ++slot;
      }
      if (slot == right.length) {
        return null;
      }
      final int last = cells[cells.length - 1];
      right[slot] = last;
      final long bit = 1L << slot;
      steps[first][START_ONE + cells.length - limit - 1] |= bit;
      for (int i = 0; i < cells.length;) {
        int end = i + 1;
        while (end < cells.length && cells[end] == cells[i]) {
          ++end;
        }
        final long[] step = steps[cells[i]];
        step[TOUCH] |= bit;
        if (end - i == 1) {
          step[AT_ONE] |= bit;
        } else if (end - i == 2) {
          step[AT_TWO] |= bit;
        }
        if (cells.length - end == 1) {
          step[ONE_LEFT] |= bit;
        } else if (cells.length - end == 2) {
          step[TWO_LEFT] |= bit;
        }
        i = end;
      }
      steps[last][FINISH] |= bit;
    }
    return new SubtriangleDeficitCounter(steps).count(0, 0, 0, 0);
  }
}
