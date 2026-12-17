package irvine.oeis.a087;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;
import irvine.util.array.LongDynamicLongArray;

/**
 * A087725 Maximum number of moves required for the n X n generalization of the sliding block 15-puzzle (or fifteen-puzzle).
 * @author Sean A. Irvine
 */
public class A087725 extends Sequence1 {

  // Only feasible for n <= 3

  private int mN = 0;

  /**
   * Count configurations by minimum distance from the given start.
   * @param hole initial zero-based position of the blank in row order
   * @param sides lengths of the axes, fastest varying first
   * @return counts starting at distance zero
   */
  public static List<Z> distances(final int hole, final int... sides) {
    int cells = 1;
    for (final int side : sides) {
      cells = Math.multiplyExact(cells, side);
    }
    if (cells > 16 || hole < 0 || hole >= cells) {
      throw new IllegalArgumentException();
    }
    final int[][] adj = new int[cells][2 * sides.length];
    final int[] degree = new int[cells];
    for (int p = 0; p < cells; ++p) {
      int stride = 1;
      for (final int side : sides) {
        final int pos = (p / stride) % side;
        if (pos > 0) {
          adj[p][degree[p]++] = p - stride;
        }
        if (pos + 1 < side) {
          adj[p][degree[p]++] = p + stride;
        }
        stride *= side;
      }
    }

    // Only the position of the blank matters up to relabeling.
    long start = 0;
    for (int k = 0; k < cells; ++k) {
      if (k != hole) {
        start |= (long) (k < hole ? k + 1 : k) << (4 * k);
      }
    }

    // BFS queue.
    final LongDynamicLongArray queue = new LongDynamicLongArray();
    final LongDynamicByteArray blanks = new LongDynamicByteArray();
    final ArrayList<Z> counts = new ArrayList<>();
    final HashSet<Long> seen = new HashSet<>();
    queue.set(0, start);
    blanks.set(0, (byte) hole);
    seen.add(start);
    int head = 0;
    int tail = 1;
    int end = 0;
    while (head < tail) {
      final long state = queue.get(head);
      final int blank = blanks.get(head) & 0xFF;
      if (head == end) {
        counts.add(Z.valueOf(tail - head));
        end = tail;
      }
      ++head;
      final int shiftBlank = 4 * blank;
      final long blankValue = (state >>> shiftBlank) & 15;
      for (int j = 0; j < degree[blank]; ++j) {
        final int target = adj[blank][j];
        final int shiftTarget = 4 * target;
        final long tile = (state >>> shiftTarget) & 15;
        // Swap the blank and the adjacent tile.
        final long diff = blankValue ^ tile;
        final long next = state ^ (diff << shiftBlank) ^ (diff << shiftTarget);
        if (seen.add(next)) {
          queue.set(tail, next);
          blanks.set(tail, (byte) target);
          ++tail;
        }
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(distances(mN * mN - 1, mN, mN).size() - 1);
  }
}
