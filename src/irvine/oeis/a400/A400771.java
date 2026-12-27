package irvine.oeis.a400;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A400771 Squares visited by knight moves on a diagonally numbered Q1 board and always taking the available unvisited square with the shortest Euclidean distance to the starting square (1,1). In the case of a tie, first squares with the shortest distance to the Q1 bisecting line are preferred, second the square with smaller row index is preferred. Starting square is labeled 1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A400771 extends FiniteSequence {

  private static int label(final int x, final int y) {
    return (x + y) * (x + y + 1) / 2 + y + 1;
  }

  /**
   * Construct the sequence.
   * @param diagonal prefer distance to the diagonal over distance to the starting square
   */
  protected A400771(final boolean diagonal) {
    super(1, FINITE, new Z[0]);
    final Set<Integer> seen = new HashSet<>();
    int x = 0;
    int y = 0;
    while (true) {
      final int square = label(x, y);
      seen.add(square);
      add(Z.valueOf(square));
      int bestX = -1;
      int bestY = -1;
      int first = Integer.MAX_VALUE;
      int second = Integer.MAX_VALUE;
      for (int u = Math.max(0, x - 2); u <= x + 2; ++u) {
        for (int v = Math.max(0, y - 2); v <= y + 2; ++v) {
          if (Math.abs((u - x) * (v - y)) == 2 && !seen.contains(label(u, v))) {
            final int d = u * u + v * v;
            final int e = Math.abs(u - v);
            final int a = diagonal ? e : d;
            final int b = diagonal ? d : e;
            if (a < first || (a == first && (b < second || (b == second && v < bestY)))) {
              first = a;
              second = b;
              bestX = u;
              bestY = v;
            }
          }
        }
      }
      if (bestX < 0) {
        break;
      }
      x = bestX;
      y = bestY;
    }
  }

  /** Construct the sequence. */
  public A400771() {
    this(false);
  }
}
