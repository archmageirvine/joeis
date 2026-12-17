package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Minimum moves to solve Luminations, by level and symmetry convention.
 * @author Gregory Morse
 */
public class Luminations extends FiniteSequence {

  // On levels 3 and 5, corners 0 and 1 are the current and previous tops.
  // The earlier top b is 0, 2 or 3. Undo a tilt by the even permutation
  // sending (1, b) to (0, 1); each row lists the old labels in new order.
  private static final int[][] UNDO = {{1, 0, 3, 2}, {}, {1, 2, 0, 3}, {1, 3, 2, 0}};

  private static boolean representative(final int[] x, final int b, final boolean rotate, final boolean reflect) {
    if (b >= 0) {
      // Only reflection interchanging the two remaining corners is possible.
      return !reflect || b == 2 || (b == 0 && x[2] <= x[3]);
    }
    if (reflect) {
      return x[1] <= x[2] && x[2] <= x[3];
    }
    return !rotate || (x[1] <= x[2] && x[1] < x[3]) || (x[1] == x[2] && x[2] == x[3]);
  }

  private static int shifts(final int level, final int corner, final int previous, final int b, final int earlier) {
    switch (level) {
      case 2:
        return corner == 0 || corner == previous ? 1 : 0;
      case 3:
        return corner == 0 && b != 0 && earlier != 0 ? 1 : 0;
      case 5:
        return (corner == 0 || corner == 1 ? 1 : 0) + (corner == b ? 1 : 0) + (corner == earlier ? 1 : 0);
      default:
        throw new IllegalArgumentException();
    }
  }

  private static List<Z> distribution(final int level, final boolean rotate, final boolean reflect) {
    final int colors = level == 2 ? 5 : level == 3 ? 6 : 9;
    final int size = colors * colors * colors * colors;
    final boolean history = level == 3 || level == 5;
    final List<Z> counts = new ArrayList<>();
    final boolean[] seen = new boolean[history ? 4 * size : size];
    final int[] queue = new int[seen.length];
    int tail = 0;
    for (int i = 0; i < seen.length; i += size) {
      if (i != size) {
        seen[i] = true;
        queue[tail++] = i;
      }
    }
    int head = 0;
    final int[] x = new int[4];
    while (head < tail) {
      final int end = tail;
      int count = 0;
      while (head < end) {
        int state = queue[head++];
        for (int j = 0; j < 4; ++j) {
          x[j] = state % colors;
          state /= colors;
        }
        final int b = history ? state : -1;
        if (representative(x, b, rotate, reflect)) {
          ++count;
        }
        // Search backwards from all red. Store the number of shifts still
        // needed, so undoing a move adds to each affected corner.
        for (int i = 0; i < 4; ++i) {
          if (i != (history ? 1 : 0)) {
            final int earlier = history ? UNDO[b][i] : -1;
            int next = history ? i : 0;
            for (int j = 3; j >= 0; --j) {
              final int corner = history ? UNDO[b][j] : j ^ i;
              next = colors * next + (x[corner] + shifts(level, corner, i, b, earlier)) % colors;
            }
            if (!seen[next]) {
              seen[next] = true;
              queue[tail++] = next;
            }
          }
        }
      }
      counts.add(Z.valueOf(count));
    }
    return counts;
  }

  /** Construct the distribution for the specified level and symmetries. */
  protected Luminations(final int level, final boolean rotate, final boolean reflect) {
    super(0, FINITE, distribution(level, rotate, reflect));
  }

  /**
   * Construct the distribution for level 2.
   * @param rotate identify rotations
   * @param reflect identify reflections as well
   */
  public Luminations(final boolean rotate, final boolean reflect) {
    this(2, rotate, reflect);
  }
}
