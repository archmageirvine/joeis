package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Distance distribution for level 2 of Luminations.
 * @author Gregory Morse
 */
public class Luminations extends FiniteSequence {

  // The upper corner is 0. The remaining three corners can be labelled,
  // cyclically ordered, or unordered.
  private static boolean representative(final int[] x, final boolean rotate, final boolean reflect) {
    if (reflect) {
      return x[1] <= x[2] && x[2] <= x[3];
    }
    return !rotate || (x[1] <= x[2] && x[1] < x[3]) || (x[1] == x[2] && x[2] == x[3]);
  }

  private static List<Z> distribution(final boolean rotate, final boolean reflect) {
    final List<Z> counts = new ArrayList<>();
    final boolean[] seen = new boolean[625];
    final int[] queue = new int[seen.length];
    seen[0] = true;
    int tail = 1;
    int head = 0;
    final int[] x = new int[4];
    while (head < tail) {
      final int end = tail;
      int count = 0;
      while (head < end) {
        int state = queue[head++];
        for (int j = 0; j < 4; ++j) {
          x[j] = state % 5;
          state /= 5;
        }
        if (representative(x, rotate, reflect)) {
          ++count;
        }
        for (int i = 1; i < 4; ++i) {
          // Advance the two lights that change height. XOR by i rotates
          // the new upper corner into slot 0 by a double transposition.
          int next = 0;
          for (int j = 3; j >= 0; --j) {
            next = 5 * next + (x[j ^ i] + (j == 0 || j == i ? 1 : 0)) % 5;
          }
          if (!seen[next]) {
            seen[next] = true;
            queue[tail++] = next;
          }
        }
      }
      counts.add(Z.valueOf(count));
    }
    return counts;
  }

  /**
   * Construct the distribution.
   * @param rotate identify rotations
   * @param reflect identify reflections as well
   */
  public Luminations(final boolean rotate, final boolean reflect) {
    super(0, FINITE, distribution(rotate, reflect));
  }
}
